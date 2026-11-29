package de.haw.hamburg.sel.ex_ecommerce;

public interface PaymentStrategy {

	// used to collect payment data from the user
	// depend on the payment method
	void collectPaymentDetails();
	
	//parameter amount: the amount to pay (totalCost)
    //return true if payment succeeded, false otherwise
	 boolean pay(int amount);
}
