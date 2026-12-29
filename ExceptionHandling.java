public class ExceptionHandling{
    public static void main(String[] args) {
        int a=5;
        int b=10;
        try {
        
        int result = a/0;
    }
    catch (ArithmeticException e) 
    {System.out.println("Error:NOT DIVIDED BY 0");

    }
    System.out.println( a+b);

}

}