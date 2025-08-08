package pkg_02_methodReference;

import java.util.Scanner;

interface PaymentService{
	void makePayment();
}

class DebitCard{
	void paymentByDebitCard() {
		System.out.println("Payment done by Debitcard!!");
	}
	
}

class CreditCard{
	void paymentByCreditCard() {
		System.out.println(" Payment done by Credit card");
	}
}

public class Method_Reference_Test {

	public static void main(String[] args) {
		DebitCard debit= new DebitCard();
		CreditCard credit=new CreditCard();
		
		
		
//		Method reference
		
		System.out.println("Choose payment option\n1.Debit card\n2.Credit card");
		
		Scanner sc =new Scanner(System.in);
		String val=sc.nextLine();
		
		if(val.equals("1")) {
			PaymentService ps=debit::paymentByDebitCard;
			ps.makePayment();
		}else if(val.equals("2")) {
			PaymentService ps=credit::paymentByCreditCard;
			ps.makePayment();
		}else {
			System.out.println("choose valid option!!");
		}
		
		
		
		
		
		
		System.out.println("============= lambda ==============");
		PaymentService service = ()->System.out.println("Debit card implimentation using lambda");
		service.makePayment();
		
		System.out.println("============= anonymous inner class ===============");
		PaymentService psA = new PaymentService() {
			
			@Override
			public void makePayment() {
				System.out.println("Cash payment by anonymous inner class!!");
				
			}
		};
	}

}
