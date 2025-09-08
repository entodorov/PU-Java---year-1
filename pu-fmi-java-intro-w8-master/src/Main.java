import java.util.Random;
import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Random randomGenerator = new Random();
    public static final int CURRENT_YEAR = 2025;
    public static final int FRUITS_AND_VEGETABLES = 1;
    public static final int SWEETS = 5;
    public static final int RARE = 1;
    public static final int OFTEN = 3;
    public static final int min = 1;

    public static void main(String[] args) {

        System.out.print("Въведете година на раждане: ");
        int birthYear = sc.nextInt();
        int age = CURRENT_YEAR - birthYear;
        int digitOne, digitTwo, digitThree, digitFour, digitFive, digitSix, digitSeven, digitEight, digitNine;
        if (birthYear == 1965) {
            digitOne = 0;
        } else {
            int max = 8;
            int randomNumber = randomGenerator.nextInt(max - min) + min;
            int result = age / randomNumber;

            int temp = result;
            while (temp >= 10) {
                temp = temp / 10;
            }
            digitOne = temp;

            if (birthYear < 1965 && digitOne % 2 == 0) {
                digitOne = digitOne + 1;
            } else if (birthYear > 1965 && digitOne % 2 != 0) {
                digitOne = digitOne + 1;
            }
        }

        if (digitOne == 0) {
            digitTwo = 9;
        } else {
            System.out.println("Въведете пола си: ");
            System.out.println("(1)Мъж");
            System.out.println("(2)Жена");
            System.out.println("(3)Не желая да отговорям");
            int gender = sc.nextInt();
            if (gender == 1) {
                digitTwo = 1;
            } else if (gender == 2) {
                digitTwo = 3;
            } else {
                int max = 10;
                int randomNumber = randomGenerator.nextInt(max - min) + min;
                if (randomNumber == 1 || randomNumber == 3) {
                    randomNumber = randomGenerator.nextInt(max - min) + min;
                }
                digitTwo = randomNumber;
            }
        }

        if (!isAdult(birthYear)) {
            System.out.println("Въведи годината на раждане на майка си: ");
            int yearMother = sc.nextInt();
            System.out.println("Въведи годината на раждане на баща си: ");
            int yearFather = sc.nextInt();
            int motherLastDigit = yearMother % 10;
            int fatherLastDigit = yearFather % 10;
            if (motherLastDigit == fatherLastDigit) {
                digitThree = (yearMother / 10) % 10;
            } else {
                digitThree = yearFather % 10;
            }
        } else {
            digitThree = 0;
        }

        System.out.println("Въведете височината си в сантиметри: ");
        double height = sc.nextDouble() / 100;
        double heightMetersSquared = height * height;
        System.out.println("Въведете килограмите си: ");
        double weight = sc.nextInt();
        double bodyMassIndex = 0;
        digitFour = (int) calculateBodyMassIndex(bodyMassIndex, weight, heightMetersSquared);

        System.out.println("Избери продукт: ");
        System.out.println("(1)Плодове и зеленчуци");
        System.out.println("(2)Месо и месни продукти");
        System.out.println("(3)Цигари и алкохол");
        System.out.println("(4)Млечни продукти");
        System.out.println("(5)Захарни изделия");
        int chosenProduct = sc.nextInt();
        System.out.println("Колко често ги купувате?");
        System.out.println("(1)Рядко");
        System.out.println("(2)Понякога");
        System.out.println("(3)Често");
        int boughtProduct = sc.nextInt();
        digitFive = chosenProduct + boughtProduct;

        int sumFiveDigits = digitOne + digitTwo + digitThree + digitFour + digitFive;
        digitSix = findDigitSix(sumFiveDigits);

        digitSeven = findDigitSeven(digitOne, digitTwo, digitThree, digitFour, digitFive, digitSix);

        digitEight = findDigitEight(age, chosenProduct, boughtProduct, digitFour);

        if (findMaxA(digitOne, digitThree, digitFive, digitSeven) > findMaxB(digitTwo, digitFour, digitSix, digitEight)) {
            digitNine = (findMaxA(digitOne, digitThree, digitFive, digitSeven) + 1);
            if (digitNine >= 9) {
                digitNine = 0;
            }
        } else if (findMaxA(digitOne, digitThree, digitFive, digitSeven) < findMaxB(digitTwo, digitFour, digitSix, digitEight)) {
            digitNine = (findMaxA(digitOne, digitThree, digitFive, digitSeven) - 1);
            if (digitNine <= 0) {
                digitNine = 1;
            }
        } else {
            digitNine = 0;
        }

        String allDigits = "" + digitOne + digitTwo + digitThree + digitFour + digitFive + digitSix + digitSeven + digitEight + digitNine;
        String barCode = generateBarCode(allDigits);
        System.out.println("Цифрите ви са: " + allDigits);
        System.out.println("Баркодът е:" + barCode);
    }

    public static boolean isAdult(int birthYear) {
        int age = CURRENT_YEAR - birthYear;
        if (age >= 18) {
            return true;
        } else {
            return false;
        }
    }

    public static double calculateBodyMassIndex(double bodyMassIndex, double weight, double heightMetersSquared) {
        bodyMassIndex = (weight / heightMetersSquared);
        if (bodyMassIndex < 16) {
            return 1;
        } else if (bodyMassIndex >= 16 && bodyMassIndex <= 16.99) {
            return 2;
        } else if (bodyMassIndex >= 17 && bodyMassIndex <= 18.49) {
            return 3;
        } else if (bodyMassIndex >= 18.5 && bodyMassIndex <= 24.99) {
            return 4;
        } else if (bodyMassIndex >= 25 && bodyMassIndex <= 29.99) {
            return 5;
        } else if (bodyMassIndex >= 30 && bodyMassIndex <= 34.99) {
            return 6;
        } else if (bodyMassIndex >= 35 && bodyMassIndex <= 39.99) {
            return 7;
        } else {
            return 8;
        }
    }

    public static int findDigitSix(int sumFiveDigits) {
        while (sumFiveDigits >= 10) {
            int sum = 0;
            while (sumFiveDigits > 0) {
                sum = sum + sumFiveDigits % 10;
                sumFiveDigits = sumFiveDigits / 10;
            }
            sumFiveDigits = sum;
        }
        return sumFiveDigits;
    }

    public static int findDigitSeven(int digitOne, int digitTwo, int digitThree, int digitFour, int digitFive, int digitSix) {
        int sum = digitOne + digitTwo + digitThree + digitFour + digitFive + digitSix;
        if (sum > 10) {
            return 7;
        } else if (sum < 10) {
            return 6;
        } else if (digitOne < digitTwo && digitTwo < digitThree && digitThree < digitFour && digitFour < digitFive && digitFive < digitSix) {
            return 5;
        } else if (digitOne == digitTwo && digitTwo == digitThree && digitThree == digitFour && digitFour == digitFive && digitFive == digitSix) {
            return 4;
        } else if ((digitOne % 2 == 0 && digitTwo % 2 == 0) || (digitThree % 2 != 0 && digitFour % 2 != 0 && digitFive % 2 != 0)) {
            return 3;
        } else if (digitOne % 2 == 0 || digitThree % 2 == 0 || digitFive % 2 == 0) {
            return 2;
        } else if (digitOne % 2 != 0 && digitThree % 2 != 0 && digitFive % 2 != 0) {
            return 1;
        } else if (digitOne % 2 == 0 && digitThree % 2 == 0 && digitFive % 2 == 0) {
            return 0;
        } else {
            return 9;
        }
    }

    public static int findDigitEight(int age, int chosenProduct, int boughtProduct, int digitFour) {
        int max = 10;
        if (age >= 18 && digitFour >= 6 && boughtProduct == OFTEN && chosenProduct == SWEETS) {
            int randomNumber = randomGenerator.nextInt(max - min) + min;
            if (randomNumber % 2 == 0) {
                return randomNumber + 1;
            } else {
                return randomNumber;
            }
        } else if (age < 18 && digitFour == 3 && boughtProduct == RARE && chosenProduct == FRUITS_AND_VEGETABLES) {
            int randomNumber = randomGenerator.nextInt(max - min) + min;
            if (randomNumber % 2 != 0) {
                return randomNumber + 1;
            } else {
                return randomNumber;
            }
        } else {
            return 0;
        }
    }

    public static int findMaxA(int digitOne, int digitThree, int digitFive, int digitSeven) {
        int maxA = digitOne;
        if (maxA < digitThree) {
            maxA = digitThree;
        }
        if (maxA < digitFive) {
            maxA = digitFive;
        }
        if (maxA < digitSeven) {
            maxA = digitSeven;
        }
        return maxA;
    }

    public static int findMaxB(int digitTwo, int digitFour, int digitSix, int digitEight) {
        int maxB = digitTwo;
        if (maxB < digitFour) {
            maxB = digitFour;
        }
        if (maxB < digitSix) {
            maxB = digitSix;
        }
        if (maxB < digitEight) {
            maxB = digitEight;
        }
        return maxB;
    }

    public static String generateBarCode(String allDigits) {
        String barCode = "";

        for (int i = 0; i < allDigits.length(); i++) {
            char digit = allDigits.charAt(i);
            switch (digit) {
                case '0':
                    barCode = barCode + '*';
                    break;
                case '1':
                    barCode = barCode + '!';
                    break;
                case '2':
                    barCode = barCode + '@';
                    break;
                case '3':
                    barCode = barCode + '#';
                    break;
                case '4':
                    barCode = barCode + '$';
                    break;
                case '5':
                    barCode = barCode + '%';
                    break;
                case '6':
                    barCode = barCode + '^';
                    break;
                case '7':
                    barCode = barCode + '&';
                    break;
                case '8':
                    barCode = barCode + '/';
                    break;
                case '9':
                    barCode = barCode + '+';
                    break;
                default:
                    return "0";
            }

        }
        return barCode;
    }
}
