import java.util.Scanner;

public class WorkshopInvoiceGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String participantName;
        int seat;
        int ticketCategory;
        String earlyBird;
        double ticketPrice;
        double subtotal;

        System.out.println("Enter participant name: ");
        participantName = sc.nextLine();
        System.out.println("Enter number of seats: ");
        seat = sc.nextInt();
        System.out.println("Enter the ticket category (1- Student, 2-Professional): ");
        ticketCategory = sc.nextInt();
        System.out.println("Are you eligible for early bird offer discount? (Y/N):");
        earlyBird = sc.next();

        if (participantName.trim().isEmpty()){
            System.out.println("Invalid namw! Name cannot be blank");
            return;
        }
        if (seat < 1 || seat > 20){
            System.out.println("Invalid seat count! Enter between 1-20");

        }
        if (ticketCategory !=1 && ticketCategory !=2){
            System.out.println("Invalid Category");
            return;
        }

        if (!earlyBird.equalsIgnoreCase("Y") && 
        !earlyBird.equalsIgnoreCase("N")){
            System.out.println("Invalid Input");
            return;

        }
        if (ticketCategory==1){
            ticketPrice=1200;
        }else{
            ticketPrice=2000;
        }
        subtotal = ticketPrice*seat;
        }
        double earlyDiscount = 0;
        
    }
