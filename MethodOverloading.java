public class MethodOverloading {
    public static void main(String[] args) {
        Overloading w1 = new Overloading();
        w1.Working(4, 10);
    }
}
class Overloading{
    void Working(){
        System.out.println("working");
    }
    void Working(int a, int b){
        System.out.println("Working2 " +(a+b));
        
    }
    void Working(int a){
        System.out.println("Working");
    }
}