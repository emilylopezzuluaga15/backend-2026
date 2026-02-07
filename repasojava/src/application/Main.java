package application;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello, world!");
        String name;
        int age;
        boolean female;


        name = "Ana";
        age = 30;
        female = true;

        System.out.println("My name is " + name);
        System.out.println("I am " + age + "Years old");
        System.out.println("Am I female?" + female);


        final int CURRENTYEAR = 2026;
        int currentYear = 2026;
        int birthYear = 1996;
        int calculatedAge = currentYear - birthYear;
        System.out.println("Calculated age: " + calculatedAge);


        for (int i = 1; i <= 10; i++) {
            System.out.println("Iteration: " + i);
        }

    }

}



