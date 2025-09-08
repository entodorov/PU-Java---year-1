import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static final int AGE_USA = 16;
    public static final int AGE_BG = 18;

    public static void main(String[] args) {
        System.out.println("What is the order amount?");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("What is the state?");
        String state = sc.nextLine();
        double taxRate = 0.055;
        double tax;
        double total;

        if (state.equalsIgnoreCase("wi") || state.equalsIgnoreCase("Wisconsin")) {
            tax = amount * taxRate;
            total = amount + tax;
            System.out.printf("The subtotal is $%.2f%n", amount);
            System.out.printf("The tax is $%.2f%n", tax);
            System.out.printf("The total is $%.2f%n", total);
        }
        else {
            System.out.printf("The total is $%.2f%n", amount);
        }

        String password = "abc$123";
        String userPassword;

        do {
            System.out.println("What is the password?");
            userPassword = sc.next();
            if (!(userPassword.equals(password))) {
                System.out.println("I don’t know you.");
            }
        } while(!(userPassword.equals(password)));
        System.out.println("Welcome!");
        System.out.println("What is your nationality?");
        String nationality = sc.next();
        System.out.println("What is your age?");
        int age = sc.nextInt();
        sc.nextLine();
        age = promptAge(age);
        retrieveDrivers(age, nationality);
        System.out.println("What is your weight in pounds?");
        double weight = sc.nextDouble();
        sc.nextLine();
        String gender;

        do {
            System.out.println("What is your gender?");
            gender = sc.nextLine().trim();
            if (!(gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female"))) {
                System.out.println("Invalid input!");
            }
        } while (!(gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female")));

        System.out.println("How much you drank?");
        double quantity = sc.nextDouble();
        System.out.println("Enter the alcohol percentage of your drink");
        double percentageAlcohol = sc.nextDouble();
        System.out.println("How many hours has it been since your last drink?");
        int hours = sc.nextInt();
        sc.nextLine();
        calculateBAC(quantity, weight, hours, gender, percentageAlcohol);

        System.out.println("What is your balance?");
        double cardBalance = sc.nextDouble();
        System.out.println("What is the APR on the card (as a percent)?");
        double apr = sc.nextDouble();
        System.out.println("What is the monthly payment you can make?");
        double monthlyPayment = sc.nextDouble();
        calculateMonthsToPayDebt(cardBalance, apr, monthlyPayment);
    }

    public static void retrieveDrivers(int age, String nationality) {
        if ((nationality.equalsIgnoreCase("usa") || nationality.equalsIgnoreCase("United States of America")) && age >= AGE_USA) {
            System.out.println("You are old enough to legally drive.");
        } else if ((nationality.equalsIgnoreCase("bg") || nationality.equalsIgnoreCase("Bulgaria")) && age >= AGE_BG) {
            System.out.println("You are old enough to legally drive.");
        } else if (age >= 21) {
            System.out.println("You are old enough to legally drive.");
        }
        else {
            System.out.println("You are not old enough to legally drive.");
        }
    }

    public static int promptAge(int age) {
        while (age <= 0) {
            System.out.println("Invalid value! Enter a number greater than 0!");
            System.out.println("What is your age?");
            age = sc.nextInt();
            sc.nextLine();
        }
        return age;
    }

    public static void calculateBAC(double quantity, double weight, int hours, String gender, double percentageAlcohol) {
        double coefficient;
        if (gender.equalsIgnoreCase("male")) {
            coefficient = 0.73;
        }
        else {
            coefficient = 0.66;
        }

        double totalAlcohol = quantity * (percentageAlcohol / 100);
        double bac = ((totalAlcohol * 5.14) / (weight * coefficient)) - (0.015 * hours);

        if (bac >= 0.08) {
            System.out.println("Your BAC is: " + Math.round(bac * 100.0) / 100.0);
            System.out.println("It is NOT legal for you to drive.");
        } else if (bac < 0) {
            System.out.println("Your BAC is 0");
            System.out.println("It is legal for you to drive.");
        }
        else {
            System.out.println("Your BAC is: " + Math.round(bac * 100.0) / 100.0);
            System.out.println("It is legal for you to drive.");
        }
    }
    
    public static void calculateMonthsToPayDebt(double cardBalance, double apr, double monthlyPayment) {
        double dailyApr = (apr / 100.00) / 365;
        double log1 = Math.log(1 + ((cardBalance / monthlyPayment) * (1 - Math.pow((1 + dailyApr), 30))));
        double log2 = Math.log(1 + dailyApr);
        int monthsNumber = (int) Math.ceil((- 1.0 / 30) * (log1 / log2));
        System.out.println("It will take you " + monthsNumber + " months to pay off this card!");
    }
}
