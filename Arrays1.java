public class Arrays1 {
    public static void main(String[] args) {
        int[] numbers = {15,19,29,10,28};
        int sum = 0;
        int min = numbers[0];
        int max = numbers[0];
        for (int num : numbers) {
            sum += num;

            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        double average = (double) sum / numbers.length;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
    }
}
