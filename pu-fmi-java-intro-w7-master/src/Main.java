import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Колко тигана има в кухнята?");
        int pans = sc.nextInt();
        System.out.print("Колко тенджери има в кухнята?");
        int pots = sc.nextInt();
        System.out.print("Колко сантиметра е широка кухнята?");
        double kitchenWidth = sc.nextInt() / 100.0;
        System.out.print("Колко сантиметра е дълга кухнята?");
        double kitchenLength = sc.nextInt() / 100.0;
        System.out.print("Колко сантиметра е висока кухнята?");
        double kitchenHeight = sc.nextInt() / 100.0;
        sc.nextLine();
        System.out.print("Как се казва главният готвач?");
        String chefName = sc.nextLine();
        System.out.print("Колко готвачи работят в кухнята?");
        int cooks = sc.nextInt();
        sc.nextLine();
        System.out.print("Колко сервитьори работят в ресторанта?");
        int waters = sc.nextInt();
        sc.nextLine();
        System.out.print("Как се казва отговорника на сосовете?");
        String sauceManager = sc.nextLine();
        System.out.print("Каква е минималната температура в кухнята?");
        double minTemp = sc.nextDouble();
        System.out.print("Каква е максималната температура в кухнята?");
        double maxTemp = sc.nextDouble();
        System.out.print("Колко парички имате в банковата си сметка?");
        double bankAccount = sc.nextDouble();
        System.out.print("Колко парички е дневният оборот на ресторанта ви?");
        double dailyIncome = sc.nextDouble();
        System.out.print("В колко часа отваряте?");
        int openHour = sc.nextInt();
        System.out.print("В колко часа затваряте?");
        int closeHour = sc.nextInt();
        double area = kitchenHeight * kitchenWidth;
        double cubicMeters =kitchenHeight * kitchenWidth * kitchenLength;

        char refrigerator = 0;
        char gasStove = 0;
        char convectionOven = 0;
        char electricGrill = 0;
        char aspirator = 0;
        System.out.print("Желаете ли да отговаряте на опционални въпроси? (Y/N)");
        char answer = sc.next().charAt(0);
        if (answer == 'Y') {
            System.out.println("Разполагате ли с хладилник? (Y/N)");
            refrigerator = sc.next().charAt(0);
            System.out.println("Разполагате ли с газов котлон? (Y/N)");
            gasStove= sc.next().charAt(0);
            System.out.println("Разполагате ли с конвектомат? (Y/N) ");
            convectionOven = sc.next().charAt(0);
            System.out.println("Разполагате ли с електрическа скара? (Y/N)");
            electricGrill = sc.next().charAt(0);
            System.out.println("Разполагате ли с аспиратор? (Y/N)");
            aspirator = sc.next().charAt(0);
            System.out.println("Всички въпроси са зададени.");
        }
        else {
            System.out.println("Всички въпроси са зададени.");
        }

        System.out.println("Какво ще хапвате?");
        System.out.println("(1) Месо");
        System.out.println("(2) Вегетарианско");
        System.out.println("(3) Десерт");
        int foodChoice = sc.nextInt();
        if (foodChoice == 1) {
            System.out.println("Колко голяма порция предпочитате?");
            System.out.println("(1) малка  - 450 грама");
            System.out.println("(2) малка  - 750 грама");
            System.out.println("(3) голяма - 950 грама");
            int portionChoice = sc.nextInt();
            System.out.println("Каква разновидност на изпичане желаете?");
            System.out.println("(1) RARE");
            System.out.println("(2) MEDIUM");
            System.out.println("(3) WELL DONE");
            int preparationChoice= sc.nextInt();
            System.out.println("Вашата поръчка е взета, моля изчакайте!");
            if (preparationChoice == 1) {
                rare(gasStove, electricGrill, minTemp, maxTemp, aspirator, portionChoice);
            } else if (preparationChoice == 2) {
                medium(convectionOven, cooks, portionChoice, chefName);
            } else if (preparationChoice == 3) {
                wellDone(closeHour, sauceManager, area, pans, pots);
            } else {
                System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
                System.out.println("Благодаря ви, че хапнахте при нас.");
            }
        }
        if (foodChoice == 2) {
            System.out.println("Какъв вид ястие предпочитате?");
            System.out.println("(1)Вегетарианско");
            System.out.println("(2)Веганско");
            System.out.println("(3)Пескатерианско");
            int chosenType = sc.nextInt();
            System.out.println("Вашата поръчка е взета, моля изчакайте!");
            if (chosenType == 1) {
                vegetarian(convectionOven, electricGrill, aspirator);
            } else if (chosenType == 2) {
                vegan(refrigerator, chefName, cooks, waters);
            } else if (chosenType == 3) {
                pescaterian(electricGrill, answer, cubicMeters, bankAccount, dailyIncome);
            } else {
                System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
                System.out.println("Благодаря ви, че хапнахте при нас.");
            }
        }
        if (foodChoice == 3) {
            System.out.println("Пристрастен ли сте към захарта?");
            char sugarPreference = sc.next().charAt(0);
            System.out.println("Какъв вид десерт предпочитате?");
            System.out.println("(1)Торта");
            System.out.println("(2)Сладолед");
            int desertChoice = sc.nextInt();
            if (desertChoice == 1) {
                cake(refrigerator, closeHour, aspirator, bankAccount, dailyIncome, chefName);
            } else if (desertChoice == 2) {
                iceCream(sugarPreference);
            }
        }
    }
    public static void rare(char gasStove, char electricGrill, double minTemp, double maxTemp, char aspirator, int portionChoice) {
        if (gasStove == 'N' && electricGrill == 'Y' && minTemp >= 36 && maxTemp <= 48 && aspirator == 'Y' && portionChoice == 1) {
            System.out.println("Вашата поръчка е изпълнена успешно.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        } else {
            System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        }
    }
    public static void medium(char convectionOven, int cooks, int portionChoice, String chefName) {
        if (convectionOven == 'Y' || cooks == 5 || portionChoice == 2 || chefName.equalsIgnoreCase("Иван")) {
            System.out.println("Вашата поръчка е изпълнена успешно.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        } else {
            System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        }
    }
    public static void wellDone(int closeHour, String sauceManager, double area, int pans, int pots) {
        if ((closeHour == 22 || sauceManager.equalsIgnoreCase("Петър") || sauceManager.equalsIgnoreCase("Радо")) && (area == 45 || pans == 3 || pots == 2)) {
            System.out.println("Вашата поръчка е изпълнена успешно.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        } else {
            System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        }
    }
    public static void vegetarian(char convectionOven, char electricGrill, char aspirator) {
        if (convectionOven == 'N' || electricGrill == 'N' || aspirator == 'N') {
            System.out.println("Вашата поръчка е изпълнена успешно.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        } else {
            System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        }
    }
    public static void vegan(char refrigerator, String chefName, int cooks, int waters) {
        if (refrigerator == 'Y' && chefName.equalsIgnoreCase("Manol") && cooks >= 3 && cooks < 11 && waters != 7) {
            System.out.println("Вашата поръчка е изпълнена успешно.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        } else {
            System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        }
    }
    public static void pescaterian(char electricGrill, char answer, double cubicMeters, double bankAccount, double dailyIncome) {
        if ((electricGrill == 'Y' || answer == 'Y') && (cubicMeters < 13 || (bankAccount < 158000 && dailyIncome < 158000))) {
            System.out.println("Вашата поръчка е изпълнена успешно.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        } else {
            System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        }
    }
    public static void cake(char refrigerator, int closeHour, char aspirator, double bankAccount, double dailyIncome, String chefName) {
        if ((refrigerator == 'Y' && closeHour == 19 && aspirator == 'N' && bankAccount >= 15000 && bankAccount <= 50000) || chefName.equals("Румен")){
            System.out.println("Вашата поръчка е изпълнена успешно.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        } else {
            System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        }
    }
    public static void iceCream(char sugarPreference) {
        System.out.println("Какъв вкус предпочитате?");
        System.out.println("(1)Ягода");
        System.out.println("(2)Банан");
        System.out.println("(3)Ванилия");
        int flavorChoice = sc.nextInt();
        System.out.println("Вашата поръчка е взета, моля изчакайте!");
        if (sugarPreference == 'N' || flavorChoice == 1) {
            System.out.println("Вашата поръчка е изпълнена успешно.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        } else {
            System.out.println("Ресторантът не може да изпълни вашата поръчка, започваме процедура по самоунищожение.");
            System.out.println("Благодаря ви, че хапнахте при нас.");
        }
    }
}
