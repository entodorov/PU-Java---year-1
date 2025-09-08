import java.util.Scanner;
public class TaskOne {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter number 1: ");
        int number1 =sc.nextInt();
        System.out.println("Enter number 2: ");
        int number2 =sc.nextInt();
        System.out.println("Enter number 3: ");
        int number3 =sc.nextInt();

        while (number1==number2 || number1==number3 || number2==number3){
            System.out.println("Please enter different numbers!");
            System.out.println("Enter number 1: ");
            number1 =sc.nextInt();
            System.out.println("Enter number 2: ");
            number2 =sc.nextInt();
            System.out.println("Enter number 3: ");
            number3 =sc.nextInt();

        }

        if (number1 > number2 && number1 > number3 ){
            System.out.println("The largerst number is: "+ number1);
        } else if (number2 > number1 && number2 > number3){

            System.out.println("The largerst number is: "+ number2);
        } else if (number3>number1 && number3>number2 ) {
            System.out.println("The largerst number is: "+ number3);
        }

    }
}
