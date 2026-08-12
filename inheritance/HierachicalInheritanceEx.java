package inheritance;
import java.util.*;

public class HierachicalInheritanceEx {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Credit Card");
        System.out.println("2. Net Banking");

        int n = sc.nextInt();

        if (n == 1) {
            CreditCard s1 = new CreditCard();
            s1.PayWitreditCard(n, n);
        }
        else if (n == 2) {
            NetBanking s2 = new NetBanking();
            s2.PayWithNetBanking(2221234L, 1223344L);
        }
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
	}

}
