package app;
import java.util.*;
import payment.Pay;
import payment.UpiPayment;
import payment.CardPayment;
import payment.NetBankingPayment;
public class PaymentApp {
	public static void main(String[] args)
	{
		Scanner s=new Scanner(System.in);
		System.out.println("**********Payment System**********");
		System.out.println("1.UPI");
		System.out.println("2.CARD");
		System.out.println("3.NET BANKING");
		System.out.println("Enter the choice:");
		int choice=s.nextInt();
		System.out.println("Enter the Amount:");
		double amount=s.nextDouble();
		Pay pay=null;
		switch(choice)
		{
		case 1: 
			pay=new UpiPayment();
			break;
		case 2: 
			pay=new CardPayment();
			break;
		case 3: 
			pay=new NetBankingPayment();
			break;
		default:
			System.out.println("Invalid choice");
			s.close();
			return;
		}
		pay.pay(amount);
		s.close();
		
	}
}
