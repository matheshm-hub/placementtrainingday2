package inheritance;

class Parent{
	int a,b;
	void display() {
		
	}
	
}
class Child extends Parent{
	void Calc() {
		super.a=10;
		super.b=5;
		int c=super.a+super.b;
		System.out.println("Addition"+c);
		super.display();
	}
}

public class InheritanceExample {

	public static void main(String[] args) {
		Child obj=new Child();
		
		obj.Calc();
		obj.a=0;
		System.out.println(obj.a);
		obj.Calc();
		System.out.println(obj.a);
		

	}

}
