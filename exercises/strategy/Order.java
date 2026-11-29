package de.haw.hamburg.sel.ex_ecommerce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;


/**
 * Order class with payment method.
 */
	

public class Order {
    private int totalCost = 0;
    private boolean isOrderClosed = false;
    private PaymentStrategy strategy;
    
    //this methode is used to set the payment strategy
    public void setStrategy( PaymentStrategy s) {
		this.strategy = s;
	}
    
    // this methode depend on the strategy choosed
    public void processOrder() {
    	 if (strategy == null) {
             throw new IllegalStateException("Payment strategy not set");
         }
    	strategy.collectPaymentDetails();
    }
    
    
    // this methode depend on the strategy choosed
    public boolean pay() {
        if (strategy == null) {
            throw new IllegalStateException("Payment strategy not set");
        }
        return strategy.pay(totalCost);
    }
    
   

    public void setTotalCost(int cost) {
        this.totalCost += cost;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public boolean isClosed() {
        return isOrderClosed;
    }

    public void setClosed() {
        isOrderClosed = true;
    }
    
}    