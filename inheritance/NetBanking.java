package inheritance;

public class NetBanking extends PaymentService {
	
	void PayWithNetBanking(long CusId,long Mobile){
		super.SendOTP(Mobile);
		System.out.println("paid with netbanking");
		
	}

}
