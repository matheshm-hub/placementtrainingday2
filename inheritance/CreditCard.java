package inheritance;

public class CreditCard extends PaymentService {
	void PayWitreditCard(long Mobile,long cardNo) {
		super.SendOTP(Mobile);
		System.out.println("purchased with credit");
	}
	

}
