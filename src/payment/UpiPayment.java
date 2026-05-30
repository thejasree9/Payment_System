package payment;

public class UpiPayment extends Pay{
	@Override
	public void pay(double amount)
	{
		System.out.println("UPI Payment successful");
		System.out.println("Amount paid: "+amount);
	}
	

}
