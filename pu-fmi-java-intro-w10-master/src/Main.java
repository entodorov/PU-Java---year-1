import java.util.Random;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Random generator = new Random();

    public static int oxygen = 200;
    public static int fuel = 100;
    public static int shipX = 1;
    public static int shipY = 1;
    public static boolean launched = false;
    public static boolean asteroidScanned = false;
    public static int asteroidSize = 0;
    public static int processedAsteroids = 0;
    public static int collectedResources = 0;

    public static void main(String[] args) {
        System.out.println("Колко астероида искате да обработите?");
        int totalAsteroids = sc.nextInt();
        sc.nextLine();
        while (processedAsteroids < totalAsteroids) {
            int asteroidX = generator.nextInt(1, 51);
            int asteroidY = generator.nextInt(1, 51);
            System.out.println("Астероид " + (processedAsteroids + 1) + " се намира на X - " + asteroidX + " и Y - " + asteroidY + "!");
            asteroidScanned = false;
            handleAsteroid(asteroidX, asteroidY, totalAsteroids);
        }
    }

    public static void handleAsteroid(int asteroidX, int asteroidY, int totalAsteroids) {
        while (true) {
            if (fuel <= 0) {
                System.out.println("Няма гориво в резервоара, моля презареди!");
                break;
            }
            if (oxygen <= 24) {
                System.out.println("Достигнахме критичен кислороден минимум!");
                break;
            }
            String command = sc.nextLine();
            String trimmedCommand = command.trim().toLowerCase();

            switch (trimmedCommand) {
                case "launch":
                    launch();
                    break;
                case "movex":
                    moveX();
                    break;
                case "movey":
                    moveY();
                    break;
                case "scan":
                    scan();
                    break;
                case "mine":
                    mine(asteroidX, asteroidY);
                    break;
                case "report":
                    report();
                    break;
                case "return":
                    if (canReturnToBase()) {
                        break;
                    }
                    break;
                default:
                    System.out.println("Невалидна команда!");
                    break;
            }
            if (processedAsteroids == totalAsteroids) {
                System.out.println("Космическата мисия е изпълнена успешно!");
                break;
            }
            if (!asteroidScanned && shipX == asteroidX && shipY == asteroidY) {
                break;
            }
        }
    }

    public static void launch() {
        if (launched) {
            System.out.println("Космическият кораб вече е изстрелян!");
        } else {
            launched = true;
            System.out.println("Космическият кораб е изстрелян в космоса!");
        }
    }

    public static void moveX() {
        if (!launched) {
            System.out.println("Космическият кораб не е изстрелян в космоса!");
        }
        String direction = sc.nextLine();
        String trimmedDirection = direction.trim().toLowerCase();
        int destinationX = sc.nextInt();
        sc.nextLine();
        if (trimmedDirection.equals("right")) {
            int move = destinationX - shipX;
            if (move > 0) {
                shipX = destinationX;
                oxygen = oxygen - move;
            }
        } else if (trimmedDirection.equals("left")) {
            int move = shipX - destinationX;
            if (move > 0) {
                shipX = destinationX;
                oxygen = oxygen - move;
            }
        } else {
            System.out.println("Невалидна посока за движение по X!");
        }
    }

    public static void moveY() {
        if (!launched) {
            System.out.println("Космическият кораб не е изстрелян в космоса!");
        }
        String direction = sc.nextLine();
        String trimmedDirection = direction.trim().toLowerCase();
        int destinationY = sc.nextInt();
        sc.nextLine();
        if (trimmedDirection.equals("up")) {
            int move = destinationY - shipY;
            if (move > 0) {
                shipY = destinationY;
                oxygen = oxygen - move;
            }
        } else if (trimmedDirection.equals("down")) {
            int move = shipY - destinationY;
            if (move > 0) {
                shipY = destinationY;
                oxygen = oxygen - move;
            }
        } else {
            System.out.println("Невалидна посока за движение по Y!");
        }
    }

    public static void scan() {
        if (!launched) {
            System.out.println("Космическият кораб не е изстрелян в космоса!");
        }
        asteroidSize = generator.nextInt(1, 16);
        asteroidScanned = true;
        System.out.println("Астероидът е идентифициран!");
    }

    public static void mine(int asteroidX, int asteroidY) {
        if (!launched) {
            System.out.println("Космическият кораб не е изстрелян в космоса!");
        }
        if (!asteroidScanned) {
            System.out.println("Грешка - некоректна последователност на използваната команда! Първо трябва да идентифицирате астероида!");
        }

        int generatedNumber = generator.nextInt(1, 21);
        System.out.println("Генерирах число от 1 до 20 - познай го, за да започна добив на ресурси от астероида!");

        while (true) {
            int guess = sc.nextInt();
            sc.nextLine();
            if (guess == generatedNumber) {
                int minedResources = asteroidSize * 2;
                collectedResources = collectedResources + minedResources;
                processedAsteroids++;
                System.out.println("Астероид на координати X - " + asteroidX + " и Y - " + asteroidY + " е обработен успешно!");
                asteroidScanned = false;
                break;
            } else {
                System.out.println("Неуспешен опит, пробвай пак!");
                fuel = fuel - 3;
                if (fuel <= 0) {
                    System.out.println("Няма гориво в резервоара, моля презареди!");
                    return;
                }
            }
        }
    }

    public static void report() {
        System.out.println("Наличното гориво е " + fuel + " литра!");
        System.out.println("Наличният кислород е за " + oxygen + " часа!");
        System.out.println("Обработените астероиди са: " + processedAsteroids + "!");
        System.out.println("Добити ресурси: " + collectedResources + "!");
    }

    public static boolean canReturnToBase() {
        if (fuel >= 10) {
            fuel = fuel - 10;
            System.out.println("Корабът се върна в базата!");
            report();
            return true;
        } else {
            System.out.println("Недостатъчно количество гориво за извършване на това действие!");
            return false;
        }
    }
}
