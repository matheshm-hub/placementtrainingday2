package inheritance;

public class BankServiceV1 {
	
	void Deposit(long accNo,float Amount) {
		System.out.println(Amount+"deposited");
		
	}
	
    void Withdraw(long accNo,float Amount) {
    	System.out.println(Amount+"withdrwn");
		
	}
    void Receipt() {
    	System.out.println("accno");
    	System.out.println("accholdername");
    	System.out.println("balance");
    	
    }



}
