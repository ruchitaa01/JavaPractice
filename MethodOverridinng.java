public class MethodOverridinng {
    public static void main(String[] args) {
        Child c1= new Child(); 
        c1.Who(7);
    }
}
class Parent{
    void Who(int a){
        System.out.println("Everybody loves Sairam");
    }
}
class Child extends Parent{
    @Override 
    void Who(int a){
        System.out.println("Sairam loves everybody");
    }
}