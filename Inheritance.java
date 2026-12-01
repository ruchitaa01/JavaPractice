
public class Inheritance {
    public static void main(String[] args) {

        int res = 0;
        Inheritance2 obj = new Inheritance2();

        res = obj.num3;
        System.out.println("Result 1: " + res);

        Inheritance1 obj2 = new Inheritance1();

        int res2 = 0;
        res2 = obj2.num1;

        System.out.println("Result 2: " + res2);
    }
}

class Inheritance1 {
    int num1 = 10;
    int num2 = 20;

    void display() {
        System.out.println("Inside display");
    }

    void fun() {
        System.out.println("Inside fun");
    }
}

class Inheritance2 extends Inheritance1 {
    int num3 = 30;
    int num4 = 40;

    void display2() {
        System.out.println("Inside display2");
    }

    void fun2() {
        System.out.println("Inside fun2");
    }
}
