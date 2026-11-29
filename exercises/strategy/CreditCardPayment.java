package de.haw.hamburg.sel.ex_ecommerce;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;


public class CreditCardPayment implements PaymentStrategy{
	private static final Map<String, String> CREDITCARD_DATA_BASE = new HashMap<>();
    private CreditCard card;
    private boolean allowUse;
    
    static {
    	CREDITCARD_DATA_BASE.put("123", "0123456789");
    	CREDITCARD_DATA_BASE.put("456", "4567890123");
    }
	
	public boolean pay(int paymentAmount) {
		if (card.getAmount() < paymentAmount) {
            System.out.println("Not enough money on the credit card!");
            return false;
        }

        card.setAmount(card.getAmount() - paymentAmount);
        System.out.println("Paying " + paymentAmount + " using Credit Card.");
        return true;
    
	}
	
    public void collectPaymentDetails() {
    	BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));
    	
        String number;
        String date;
        String cvv;
        
    	try {
    		
    		
            while (!allowUse) {
            	//reade user input
                System.out.print("Enter the Credit Card number: ");
                number = READER.readLine();
                System.out.print("Enter the expiration date of your card ");
                date = READER.readLine();
                System.out.print("Enter the cvv of your card ");
                cvv = READER.readLine();
                
               // save the values 
                card = new CreditCard(number, date, cvv);
                System.out.println("Credit card data has been collected.");
                if (verifyCardCredentials(number, cvv)) {
                    System.out.println("Data verification has been successful.");
                } else {
                    System.out.println("Wrong number or cvv");
                }
            }
            
            
            
        }
    	
    	
    	catch (IOException ex) {
            ex.printStackTrace();
        }
    }
	
	
    private boolean verifyCardCredentials(String cvv, String number) {
    	setAllowUse(cvv.equals(CREDITCARD_DATA_BASE.get(number)));
        return allowUse;
    }
    
    private void setAllowUse(boolean allowUse) {
        this.allowUse = allowUse;
    }

	
	
	
}
