package Encapsulation;

class A {
    int num1;

    int add(int a, int b) {
        return a + b;
    }
}

class B extends A {
    int num2;

    int mul(int a, int b) {
        return a * b;
    }
}

class C extends B {
    void Calc() {
        num1 = 5;
        num2 = 4;

        System.out.println(add(num1, num2));
        System.out.println(mul(num1, num2));
    }
}

public class multilevel {
    public static void main(String[] args) {
        C v1 = new C();
        v1.Calc();
    }
}
