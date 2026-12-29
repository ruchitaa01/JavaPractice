public class ClassesAndObjects {
    public static void main (String[] args){
        Cars c1 = new Cars("tata");
        Cars c3 = new Cars("hyundai");
        c1.Working();
        c3.Working();
        // Cars c2 = new Cars();
        // c1.brand = "Rolls Royce";
        // c1.km = 10;
        // c1.Working();
        // c1.Running();
        // c2.brand = "Tata";
        // c2.km = 20;
        // c2.Working();
        // c2.Running();
        // System.out.println(c1.brand);
    }
}

class Cars{
    String brand;
    int km;

    void Working(){
        System.out.println("THE CAR " + brand +" IS WORKING");
    }
    void Running(){
        System.out.println("TOTAL DISTANCE IS " +km + " COVERED BY THE CAR");
    }
  
    Cars(String brand, int km){
        this.brand=brand;
        this.km=km;
        System.out.println("yes Ruchita is god");
    }
    Cars(String brand){
        this.brand=brand;
        System.out.println("Ofcourse she is!!");
    }
}