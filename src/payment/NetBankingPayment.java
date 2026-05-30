package payment;

public class NetBankingPayment extends Pay {
	@Override
	public void pay(double amount)
	{
		System.out.println("Card Payment successful");
		System.out.println("Amount paid: "+amount);
	}

}
