import java.util.Scanner;
import java.util.Random;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Random generator = new Random();

    public static int fuel = 90;
    public static int oxygen = 168;
    public static int holesFilled = 0;
    public static boolean isSystemOn = false;
    public static String activeHand = null;
    public static int coordinateX = 1;
    public static int coordinateY = 1;

    public static void main(String[] args) {
        System.out.print("Колко дупки искате да запълните?");
        int holesNum = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= holesNum; i++) {
            int holeX = generator.nextInt(1, 50);
            int holeY = generator.nextInt(1, 50);
            sc.nextLine();
            System.out.println("Дупка " + i + " се намира на X - " + holeX + " и Y - " + holeY);
            boolean isHoleCompleted = false;
            boolean isIdentified = false;
            boolean isCutDone = false;
            int cutNumber = 0;

            while (!isHoleCompleted) {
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
                    case "turnon":
                        isSystemOn = true;
                        System.out.println("Системата е включена!");
                        break;
                    case "load":
                        if (!isSystemOn) {
                            printSystemOff();
                            break;
                        } else {
                            String handToLoad = sc.nextLine();
                            String trimmedHandToLoad = handToLoad.trim().toLowerCase();
                            loadHand(trimmedHandToLoad);
                            break;
                        }
                    case "unload":
                        if (!isSystemOn) {
                            printSystemOff();
                            break;
                        } else {
                            unloadHand();
                            break;
                        }
                    case "movex":
                        if (!isSystemOn) {
                            printSystemOff();
                            break;
                        } else {
                            String directionX = sc.nextLine();
                            String trimmedDirectionX = directionX.trim().toLowerCase();
                            int positionX = sc.nextInt();
                            sc.nextLine();
                            moveX(trimmedDirectionX, positionX);
                            break;
                        }
                    case "movey":
                        if (!isSystemOn) {
                            printSystemOff();
                            break;
                        } else {
                            String directionY = sc.nextLine();
                            String trimmedDirectionY = directionY.trim().toLowerCase();
                            int positionY = sc.nextInt();
                            sc.nextLine();
                            moveY(trimmedDirectionY, positionY);
                            break;
                        }
                    case "identify":
                        if (!isSystemOn) {
                            printSystemOff();
                            break;
                        } else {
                            System.out.println("Дупката е идентифицирана!");
                            isIdentified = true;
                            break;
                        }
                    case "cut":
                        if (!isIdentified) {
                            System.out.println("Грешка - некоректна последователност на използваната команда!");
                            break;
                        } else {
                            cutNumber = cut();
                            isCutDone = true;
                            break;
                        }
                    case "fill":
                        if (!isCutDone) {
                            System.out.println("Грешка - некоректна последователност на използваната команда!");
                            break;
                        } else {
                            fill(cutNumber);
                            holesFilled++;
                            break;
                        }
                    case "finish":
                        System.out.println("Дупка на координати " + holeX + " и " + holeY + " е запълнена успешно!");
                        isHoleCompleted = true;
                        break;
                    case "status":
                        System.out.println("Наличното гориво е " + fuel + " литра!");
                        System.out.println("Наличният кислород е за " + oxygen + " часа!");
                        System.out.println("Запълнените дупки са: " + holesFilled + "!");
                        break;
                    default:
                        System.out.println("Невалидна команда!");
                        break;
                }
            }
        }
        System.out.println("Мисията е изпълнена успешно!");
    }

    public static void printSystemOff() {
        System.out.println("Озонобъркачката не е включена - включете я преди да правите каквото и да е било!");
    }

    public static void loadHand(String trimmedHandToLoad) {
        if (!trimmedHandToLoad.equalsIgnoreCase("A") && !trimmedHandToLoad.equalsIgnoreCase("B") && !trimmedHandToLoad.equalsIgnoreCase("C")) {
            System.out.println("Не разполагате с подобно устройство!");
        }
        else if (activeHand != null) {
            System.out.println("Не може да включите нова ръка!");
        } else {
            activeHand = trimmedHandToLoad;
            fuel--;
            System.out.println("Ръка " + trimmedHandToLoad + " е включена успешно!");
        }
    }

    public static void unloadHand() {
        if (activeHand == null) {
            System.out.println("Няма активна ръка за изключване!");
        } else {
            System.out.println("Ръка " + activeHand + " е изключена успешно!");
            activeHand = null;
        }
    }

    public static void moveX(String trimmedDirectionX, int positionX) {
        int movementDistanceX = Math.abs(coordinateX - positionX);
        oxygen = oxygen - movementDistanceX;
        coordinateX = positionX;
    }

    public static void moveY(String trimmedDirectionY, int positionY) {
        int movementDistanceY = Math.abs(coordinateY - positionY);
        oxygen = oxygen - movementDistanceY;
        coordinateY = positionY;
    }

    public static int cut() {
        int randomNumber = generator.nextInt(1, 20);
        sc.nextLine();
        System.out.println("Генерирах число от 1 до 20 - познай го, за да отрежа дупката!");
        while (true) {
            int guess = sc.nextInt();
            sc.nextLine();
            if (guess == randomNumber) {
                System.out.println("Операцията cut е изпълнена успешно!");
                return randomNumber;
            } else {
                System.out.println("Неуспешен опит пробвай пак!");
                oxygen--;
            }
        }
    }

    public static void fill(int cutNumber) {
        int randomNumber = generator.nextInt(1, 20) + cutNumber;
        sc.nextLine();
        System.out.println("Генерирх число от 1 до 20 и го събрах с " + cutNumber + ", познай го, за да запълня дупката!");
        while (true) {
            int guess = sc.nextInt();
            sc.nextLine();
            if (guess == randomNumber) {
                System.out.println("Операцията fill е изпълнена успешно!");
                break;
            } else {
                System.out.println("Неуспешен опит пробвай пак!");
                fuel--;
            }
        }
    }
}