public class TaskThree {
    public static void main(String[] args) {
        int number = 345;
        int a, b, c;
        a = number / 100;
        b = number / 10 % 10;
        c = number % 10;
        int sum = a + b + c;
        System.out.println("Сумата на цифрите на числото 345 е: " + sum);
    }
}
