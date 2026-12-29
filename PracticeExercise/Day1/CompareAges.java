
public class CompareAges {

    public static void main(String[] args) {
        int age1 = 25;
        int age2 = 20;

        boolean firstIsGreater = age1 > age2;
        boolean secondIsGreater = age1 < age2;
        boolean bothAreEqual = age1 == age2;
        boolean bothAreNotEqual = age1 != age2;
        System.out.println("First Person's Age = " + age1);
        System.out.println("Second Person's Age = " + age2);

        System.out.println("First age is greater: " + firstIsGreater);
        System.out.println("Second age is greater: " + secondIsGreater);
        System.out.println("Both ages are equal: " + bothAreEqual);
        System.out.println("Both ages are not equal: " + bothAreNotEqual);
    }
}
