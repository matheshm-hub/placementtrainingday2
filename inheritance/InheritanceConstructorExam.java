package inheritance;

class y{
	y(int num){
		System.out.println("y"+num);
	}
	
}
class z extends y{
	z(int num){
		super(num);
		System.out.println("z");
	}
}

public class InheritanceConstructorExam {

	public static void main(String[] args) {
		z ob1=new z(10);

	}

}
