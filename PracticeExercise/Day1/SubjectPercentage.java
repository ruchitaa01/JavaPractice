
public class SubjectPercentage {

    public static void main(String[] args) {

        double subject1 = 80;
        double subject2 = 75;
        double subject3 = 90;
        double subject4 = 85;
        double subject5 = 70;
        double subject6 = 80;

        double total = subject1 + subject2 + subject3 + subject4 + subject5 + subject6;

        double percentage = (total / 600) * 100;

        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");
    }
}
