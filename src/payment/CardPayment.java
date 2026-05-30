package payment;

public class CardPayment extends Pay{
	
	@Override
	public void pay(double amount)
	{
		System.out.println("Card Payment successful");
		System.out.println("Amount paid: "+amount);
	}

}
