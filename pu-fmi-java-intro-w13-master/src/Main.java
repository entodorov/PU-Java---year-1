import java.util.Scanner;
import java.util.Random;

public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static Random generator = new Random();
    public static final int EXIT = 10;

    public static void main(String[] args) {
        System.out.println("Въведете колко числа искате: ");
        int count = sc.nextInt();
        int[] numbers = new  int[count];
        inputNumbersArray(numbers, count);
        printOptions();
        int choice;
        do {
            System.out.println("Въведете номер на опцията: ");
            choice = sc.nextInt();
            if (choice == EXIT) {
                break;
            }
            findOption(choice, numbers);
            System.out.println();
        } while (returnToOptions());
    }

    public static void printOptions() {
        System.out.println("Меню с опции:");
        System.out.println("1. Търсене на позиция на конкретно число");
        System.out.println("2. Разбъркване на числата");
        System.out.println("3. Изчисляване на сбора на всички числа");
        System.out.println("4. Намиране на най-голямото число");
        System.out.println("5. Намиране на най-малкото число");
        System.out.println("6. Намиране средно-аритметично на числата");
        System.out.println("7. Проверка за симетричност на масива от числа");
        System.out.println("8. Обръщане на масива от числа");
        System.out.println("9. Визуализирай въведените числа");
        System.out.println("10. Изход");
    }

    public static void inputNumbersArray(int[] numbers, int count) {
        for (int i = 0; i < count; i ++) {
            do {
                int number = i + 1;
                System.out.println("Въведте число " + number + ": ");
                numbers[i] = sc.nextInt();
            } while (numbers[i] < 0 || numbers[i] > 100);
        }
    }

    public static void findOption(int choice, int[] numbers) {
        switch (choice) {
            case 1:
                System.out.println("Въведете число, което искате да намерите: ");
                int value = sc.nextInt();
                bubbleSort(numbers);
                binarySearch(value, numbers);
                break;
            case 2:
                shuffleArray(numbers);
                break;
            case 3:
                findSumOfTheNumbers(numbers);
                break;
            case 4:
                findMaxNumber(numbers);
                break;
            case 5:
                findMinNumber(numbers);
                break;
            case 6:
                findAverage(numbers);
                break;
            case 7:
                checkSymmetry(numbers);
                break;
            case 8:
                System.out.println();
                revertArray(numbers);
                break;
            case 9:
                outputArray(numbers);
                break;
            case 10:
                break;
        }
    }

    public static void bubbleSort(int[] numbers) {
        int[] numbers2 = new int[numbers.length];
        for (int i = 0; i < numbers.length; i ++) {
            numbers2[i] = numbers[i];
        }
        for(int i = 0; i < numbers2.length -1; i ++) {
            for(int j = 0; j < numbers2.length - i - 1; j ++) {
                if (numbers2[j] > numbers2[j + 1]) {
                    int temp = numbers2[j];
                    numbers2[j] = numbers2[j + 1];
                    numbers2[j + 1] = temp;
                }
            }
        }
    }

    public static void binarySearch(int value, int[] numbers) {
        int left = 0;
        int right = numbers.length - 1;
        int middle;
        while (left <= right) {
            middle = (left + right)/2;
            if (numbers[middle] == value) {
                System.out.println("Числото " + numbers[middle] + " е намерено на позиция " + middle);
                break;
            }
            if (numbers[middle] < value) {
                left = middle + 1;
            } else if (numbers[middle] > value) {
                right = middle - 1;
            }
            else {
                System.out.println("Числото не е намерено!");
            }
        }
    }

    public static boolean returnToOptions() {
        System.out.println("Искате ли да се врънете до менюто с опциите?");
        sc.nextLine();
        String answer = sc.nextLine();
        if(answer.equalsIgnoreCase("да")) {
            return true;
        }
        else {
            return false;
        }
    }

    public static void shuffleArray(int[] numbers) {
        int[] numbers2 = new int[numbers.length];

        for (int i = 0; i < numbers.length; i ++) {
            numbers2[i] = numbers[i];
        }

        for (int i = numbers2.length - 1; i > 0; i--) {
            int j = generator.nextInt(i + 1);
            int temp = numbers2[i];
            numbers2[i] = numbers2[j];
            numbers2[j] = temp;
        }

        System.out.println("Разбъркан масив:");

        for (int i = 0; i < numbers2.length; i++) {
            System.out.print(numbers2[i] + " ");
        }
    }

    public static void findSumOfTheNumbers(int[] numbers) {
        int sum = 0;

        for (int i = 0; i < numbers.length; i ++) {
            sum = sum + numbers[i];
        }
        System.out.println(sum);
    }

    public static void findMaxNumber(int[] numbers) {
        int max = numbers[0];

        for (int i = 0; i < numbers.length; i ++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        System.out.println(max);
    }

    public static void findMinNumber(int[] numbers) {
        int min = numbers[0];

        for (int i = 0; i < numbers.length; i ++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        System.out.println(min);
    }

    public static void findAverage(int[] numbers) {
        int sum = 0;
        int average = 0;

        for (int i = 0; i < numbers.length; i ++) {
            sum = sum + numbers[i];
        }
        average = sum / numbers.length;
        System.out.println(average);
    }

    public static void checkSymmetry(int[] numbers) {
        boolean isSymmetric = true;

        for (int i = 0; i < numbers.length / 2; i++) {
            if (numbers[i] != numbers[numbers.length - 1 - i]) {
                isSymmetric = false;
                break;
            }
        }
        if (isSymmetric) {
            System.out.println("Масивът е симетричен");
        } else {
            System.out.println("Масивът не е симетричен");
        }
    }

    public static void revertArray(int[] numbers) {
        int[] numbers2 = new int[numbers.length];

        for (int i = 0; i < numbers.length; i ++) {
            numbers2[i] = numbers[i];
        }
        int temp = numbers2[0];
        
        for (int i = 0; i < numbers2.length / 2; i++) {
            temp = numbers2[i];
            numbers2[i] = numbers[numbers2.length - 1 - i];
            numbers2[numbers2.length - 1 - i] = temp;
        }
        for (int i = 0; i < numbers2.length; i ++) {
            System.out.print(numbers2[i] + " ");
        }
    }

    public static void outputArray(int[] numbers) {
        for (int i = 0; i < numbers.length; i ++) {
            System.out.print(numbers[i] + " ");
        }
    }
}