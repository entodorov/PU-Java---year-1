import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Мазе бот v1 на Вашите услуги");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your surname: ");
        String surname = sc.nextLine();
        System.out.print("Enter your faculty number: ");
        String studentNumber = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Добре дошъл в мазето на баба " + name + " " + surname);
        System.out.println("Ти се идентифицира с номер " + studentNumber);
        System.out.println("Ти си на " + age + " години");

        String qbulkovoVino = "ябълково вино";
        String pushenoMeso = "пушено месо";
        String slivovMarmalad = "сливов мармалад";
        String marinovaniChushki = "мариновани чушки";
        String prasenceKasichka = "прасенце касичка";
        int kolichestvoVino = 10;
        int kolichestvoMeso = 5;
        int kolichestvoMarmalad = 9;
        int kolichestvoChushki = 4;
        double kolichestvoSpestqvaniq = 184.35;

        String signatureVino = "C7544_10";
        String signatureMeso = "M7441_5";
        String signatureMarmalad = "S6491_9";
        String signatureChushki = "P7485_4";
        String signatureKasichka = "B6584_184.35";

        System.out.println("Отчет за продуктите в мазето");
        System.out.println("========================================================");
        System.out.println("|продукт\t\t\t\t|брой\t\t|нов сериен номер  |");
        System.out.println("========================================================");
        System.out.println("|ябълково вино\t\t\t|10\t\t\t|C7544_10\t\t   |");
        System.out.println("|пушено месо\t\t\t|5\t\t\t|M7441_5\t\t   |");
        System.out.println("|сливов мармалад\t\t|9\t\t\t|S6491_9\t\t   |");
        System.out.println("|мариновани чушки\t\t|4\t\t\t|P7485_4\t\t   |");
        System.out.println("|прасенце касичка\t\t|184.35\t\t|B6584_184.35\t   |");
        System.out.println("========================================================");
    }
}