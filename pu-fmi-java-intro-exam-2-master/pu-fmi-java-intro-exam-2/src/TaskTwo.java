import java.util.Scanner;
import java.util.Random;

public class TaskTwo {
    public static Scanner sc = new Scanner(System.in);
    public static Random generator = new Random();

    public static void main(String[] args) {
        System.out.println("Нека играем на \"Познай числото\".");
        int answer;
        do {
            System.out.println("Избери ниво на трудност (1, 2 или 3): ");
            answer = sc.nextInt();
            if (answer!=1 && answer != 2 && answer!=3){
                System.out.println("Невалидно ниво на трудност! Опитай отново!");
            }
        } while (answer != 1 && answer != 2 && answer !=3);

        int randomNumber;
        if (answer == 1) {
            randomNumber = generator.nextInt(1,11);
        } else if (answer == 2) {
            randomNumber = generator.nextInt(1,101);
        } else {
            randomNumber = generator.nextInt(1,1001);
        }

        System.out.println("Генерирах случайно число. Опитай да го познаеш. Какво е твоето предположение?");
        int answer2 = sc.nextInt();
        int counter = 1;

        while (answer2 != randomNumber){
            if (answer2 > randomNumber){
                System.out.println("Твърде високо. Опитай пак: ");
                answer2 = sc.nextInt();
            } else {
                System.out.println("Твърде ниско. Опитай пак");
                answer2 = sc.nextInt();
            }
            counter++;
        }
        System.out.println("Поздравления! Позна числото след "+counter+ " опита!");
    }
}
