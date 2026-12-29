package hardworkingexercise;
public class LetItGo {
    public static void main(String[]args){
        Library book1 = new Library("Ruchita Muneshwar", "Let IT Go", 990);
        book1.Details();
    }
   
}

 class Library{
        String author;
        String title;
        int price;

        void Details(){
            System.out.println("AUTHOR'S NAME IS " +author + " WHO WROTE THE BOOK " +title + " HAS PRICE OF " +price );
        }
    
    Library(String author, String title, int price){
        this.author=author;
        this.title=title;
        this.price=price;
        System.out.println("THE BEST SELLING AUTHOR OF ALL TIME");
    }
 }