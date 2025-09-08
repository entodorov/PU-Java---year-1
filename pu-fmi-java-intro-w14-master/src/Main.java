import java.util.*;

public class Main {
    // Визуализация - 2D матрица
    static int rows = 4;
    static int cols = 8;
    static String[][] board = new String[rows][cols];
    static int totalPositions = (cols * 2) + ((rows - 2) * 2); // 20 border tiles

    // Игрова логика - 1D масив за border позиции
    static String[] borderTiles = new String[totalPositions];

    // Играчи
    static int[] playerPositions = new int[]{0, 0}; // Both start at position 0 (Start)
    static int[] chocolateMoney = new int[]{1000, 1000}; // Player 0 (Human), Player 1 (Bot)
    static String[] playerNames = {"Играч", "ПЪЛЕН БОТ"};

    // Капани - използваме масив вместо List за по-голяма ефективност
    static int[][] traps = new int[totalPositions][2]; // [position][0=owner, 1=trapType]
    static boolean[] hasTrap = new boolean[totalPositions];

    // Инвестиции
    static int[][] investments = new int[2][6]; // [player][company] = amount
    static String[] companyNames = {"Macrosoft", "Bombs Away", "GreenTech", "CryptoMax", "FoodChain", "AutoDrive"};
    static int[] minInvestment = {50, 400, 100, 200, 75, 300};
    static double[] coefficient = {5.0, 0.5, 3.0, 8.0, 2.0, 4.5};

    // Зли планове за Steal квадратите
    static int[] evilPlans = {0, 0}; // активен зъл план за всеки играч
    static boolean[] hasActivePlan = {false, false};

    static Random random = new Random();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        setupBoard();
        populateBorderTiles();

        System.out.println("🎰 Добре дошли в Инвестиционната игра!");
        System.out.println("Вие сте " + playerNames[0] + ", противникът ви е " + playerNames[1]);

        int currentPlayer = random.nextInt(2);
        System.out.println("Случайно избиране кой започва първи... " + playerNames[currentPlayer] + " започва!\n");

        boolean[] completedCycle = {false, false};
        int cycleCount = 0;

        while (!isGameOver()) {
            printBoard();
            printPlayerStatus();

            System.out.println("\n=== ХОД НА " + playerNames[currentPlayer].toUpperCase() + " ===");

            if (currentPlayer == 0) {
                System.out.println("Натиснете Enter за да хвърлите зар...");
                scanner.nextLine();
            } else {
                try { Thread.sleep(1500); } catch (InterruptedException e) {}
            }

            // Хвърляме 2-стенен зар
            int move = rollDice(2);
            System.out.println("🎲 Хвърли " + move + " на 2-стенен зар");

            // Движим играча
            int oldPosition = playerPositions[currentPlayer];
            playerPositions[currentPlayer] = (playerPositions[currentPlayer] + move) % totalPositions;
            int newPosition = playerPositions[currentPlayer];

            System.out.println(playerNames[currentPlayer] + " се премести от позиция " + oldPosition +
                    " на позиция " + newPosition + " (" + borderTiles[newPosition] + ")");

            // Проверяваме дали е завършен цикъл
            if (oldPosition > newPosition || (oldPosition + move >= totalPositions)) {
                completedCycle[currentPlayer] = true;
                System.out.println("🏁 " + playerNames[currentPlayer] + " завърши цикъл!");
            }

            // Изпълняваме действието на квадрата
            handleTileEffect(currentPlayer, newPosition);

            // Проверяваме дали и двамата са завършили цикъла
            if (completedCycle[0] && completedCycle[1]) {
                endCycle();
                cycleCount++;
                completedCycle[0] = completedCycle[1] = false;

                // Определяме кой започва следващия цикъл
                if (chocolateMoney[0] > chocolateMoney[1]) {
                    currentPlayer = 0;
                } else if (chocolateMoney[1] > chocolateMoney[0]) {
                    currentPlayer = 1;
                }
                System.out.println("🔄 Нов цикъл! " + playerNames[currentPlayer] + " започва първи.");
                continue;
            }

            // Сменяме играча
            currentPlayer = (currentPlayer + 1) % 2;

            if (isGameOver()) break;
        }

        announceWinner();
    }

    public static void setupBoard() {
        // 7 Trap, 3 Invest, 3 Party, 3 Chance, 3 Steal (без Start)
        String allSquares = "TTTTTTTIIIPPPCCCSSS";

        List<Character> squares = new ArrayList<>();
        for (char c : allSquares.toCharArray()) {
            squares.add(c);
        }
        Collections.shuffle(squares);

        // Запълваме границите на дъската
        // Лява и дясна колона
        for (int i = 0; i < rows; i++) {
            board[i][0] = squares.remove(0).toString();
            if (i == rows - 1) {
                board[i][cols - 1] = "S"; // Start позицията
            } else {
                board[i][cols - 1] = squares.remove(0).toString();
            }
        }

        // Горен и долен ред (без ъглите)
        for (int j = 1; j < cols - 1; j++) {
            board[0][j] = squares.remove(0).toString();
            board[rows - 1][j] = squares.remove(0).toString();
        }

        // Запълваме вътрешността с празни места
        for (int i = 1; i < rows - 1; i++) {
            for (int j = 1; j < cols - 1; j++) {
                board[i][j] = " ";
            }
        }
    }

    public static void populateBorderTiles() {
        int index = 0;

        // 1. Долен ред (дясно към ляво)
        for (int j = cols - 1; j >= 0; j--) {
            borderTiles[index++] = board[rows - 1][j];
        }

        // 2. Лява колона (долу-1 към горе)
        for (int i = rows - 2; i >= 0; i--) {
            borderTiles[index++] = board[i][0];
        }

        // 3. Горен ред (ляво+1 към дясно)
        for (int j = 1; j < cols; j++) {
            borderTiles[index++] = board[0][j];
        }

        // 4. Дясна колона (горе+1 към долу-2)
        for (int i = 1; i < rows - 1; i++) {
            borderTiles[index++] = board[i][cols - 1];
        }
    }

    public static void printBoard() {
        System.out.println("\n🎲 ═══ ИГРАЛНО ПОЛЕ ═══");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                String cell = board[i][j];

                // Добавяме индикатори за играчите
                int borderIndex = getBorderIndex(i, j);
                if (borderIndex != -1) {
                    String playerIndicator = "";
                    if (playerPositions[0] == borderIndex && playerPositions[1] == borderIndex) {
                        playerIndicator = "[1,2]";
                    } else if (playerPositions[0] == borderIndex) {
                        playerIndicator = "[1]";
                    } else if (playerPositions[1] == borderIndex) {
                        playerIndicator = "[2]";
                    }

                    // Добавяме индикатор за капан
                    String trapIndicator = hasTrap[borderIndex] ? "💣" : "";

                    System.out.printf("|%-4s", cell + playerIndicator + trapIndicator);
                } else {
                    System.out.printf("|%-4s", cell.equals(" ") ? "    " : cell);
                }
            }
            System.out.println("|");
        }
        System.out.println();
    }

    public static void printPlayerStatus() {
        System.out.println("💰 ═══ СТАТУС НА ИГРАЧИТЕ ═══");
        for (int i = 0; i < 2; i++) {
            System.out.println(playerNames[i] + ": " + chocolateMoney[i] + " парички, позиция " +
                    playerPositions[i] + " (" + borderTiles[playerPositions[i]] + ")");
        }
    }

    public static int getBorderIndex(int i, int j) {
        // Връща индекса в borderTiles масива за дадена 2D позиция
        int index = 0;

        // Долен ред
        if (i == rows - 1) {
            return cols - 1 - j;
        }
        index += cols;

        // Лява колона
        if (j == 0 && i < rows - 1) {
            return index + (rows - 2 - i);
        }
        index += (rows - 2);

        // Горен ред
        if (i == 0 && j > 0) {
            return index + (j - 1);
        }
        index += (cols - 1);

        // Дясна колона
        if (j == cols - 1 && i > 0 && i < rows - 1) {
            return index + (i - 1);
        }

        return -1; // Не е border позиция
    }

    public static void handleTileEffect(int player, int position) {
        String tile = borderTiles[position];

        // Първо проверяваме за капан
        if (hasTrap[position]) {
            activateTrap(player, position);
            return;
        }

        switch (tile) {
            case "St": // Start
                System.out.println("🏠 Стартова позиция - получавате бонус от 100 парички!");
                chocolateMoney[player] += 100;
                break;

            case "T": // Trap
                handleTrapSquare(player, position);
                break;

            case "I": // Invest
                handleInvestSquare(player);
                break;

            case "P": // Party hard
                chocolateMoney[player] -= 25;
                System.out.println("🎉 Парти време! " + playerNames[player] + " губи 25 парички.");
                if (chocolateMoney[player] < 0) chocolateMoney[player] = 0;
                break;

            case "C": // Chance
                handleChanceSquare(player);
                break;

            case "S": // Steal
                handleStealSquare(player, position);
                break;
        }
    }

    public static void handleTrapSquare(int player, int position) {
        if (hasTrap[position]) {
            System.out.println("⚠️ Вече има капан на тази позиция!");
            return;
        }

        boolean placeTrap = false;

        if (player == 1) { // Бот
            placeTrap = random.nextBoolean() && chocolateMoney[player] >= 100;
        } else { // Човек
            System.out.println("🪤 Желаете ли да заложите капан?");
            System.out.println("(1) Данъчна ревизия - 100 парички (отнема 10% от парите)");
            System.out.println("(2) Хакерска атака - 150 парички (отнема 200 парички)");
            System.out.println("(3) Съдебно дело - 200 парички (отнема 300 парички)");
            System.out.println("(4) Банкова блокада - 250 парички (отнема 50% от парите)");
            System.out.println("(5) Корп. шпионаж - 300 парички (краде инвестиция)");
            System.out.println("(N) Не искам да заложа капан");

            String choice = scanner.nextLine().toUpperCase();

            if (choice.matches("[1-5]")) {
                int trapType = Integer.parseInt(choice);
                int[] trapCosts = {0, 100, 150, 200, 250, 300};

                if (chocolateMoney[player] >= trapCosts[trapType]) {
                    chocolateMoney[player] -= trapCosts[trapType];
                    hasTrap[position] = true;
                    traps[position][0] = player;
                    traps[position][1] = trapType;
                    System.out.println("✅ Капан поставен за " + trapCosts[trapType] + " парички!");
                } else {
                    System.out.println("❌ Няма достатъчно пари за този капан!");
                }
            }
        }

        if (player == 1 && placeTrap) {
            int trapType = random.nextInt(5) + 1;
            int[] trapCosts = {0, 100, 150, 200, 250, 300};
            chocolateMoney[player] -= trapCosts[trapType];
            hasTrap[position] = true;
            traps[position][0] = player;
            traps[position][1] = trapType;
            System.out.println("🤖 Ботът постави капан тип " + trapType + "!");
        }
    }

    public static void activateTrap(int player, int position) {
        int owner = traps[position][0];
        int trapType = traps[position][1];

        if (player == owner) {
            // Собственикът попада в собствен капан
            int escape = rollDice(10);
            System.out.println("🎲 Хвърли зар за спасение: " + escape);
            if (escape % 3 == 0) {
                System.out.println("🍀 " + playerNames[player] + " се измъкна от собствения си капан!");
                return;
            }
            System.out.println("💥 " + playerNames[player] + " попадна в собствения си капан!");
        } else {
            System.out.println("💥 " + playerNames[player] + " попадна в капан на " + playerNames[owner] + "!");
        }

        // Активираме капана
        executeTrapEffect(player, trapType);

        // Премахваме капана
        hasTrap[position] = false;
    }

    public static void executeTrapEffect(int player, int trapType) {
        switch (trapType) {
            case 1: // Данъчна ревизия
                int tax = chocolateMoney[player] / 10;
                chocolateMoney[player] -= tax;
                System.out.println("📋 Данъчна ревизия! Губите " + tax + " парички (10%)");
                break;
            case 2: // Хакерска атака
                chocolateMoney[player] -= 200;
                System.out.println("💻 Хакерска атака! Губите 200 парички");
                break;
            case 3: // Съдебно дело
                chocolateMoney[player] -= 300;
                System.out.println("⚖️ Съдебно дело! Губите 300 парички");
                break;
            case 4: // Банкова блокада
                int blocked = chocolateMoney[player] / 2;
                chocolateMoney[player] -= blocked;
                System.out.println("🏛️ Банкова блокада! Губите " + blocked + " парички (50%)");
                break;
            case 5: // Корпоративен шпионаж
                // Губим случайна инвестиция
                for (int i = 0; i < 6; i++) {
                    if (investments[player][i] > 0) {
                        System.out.println("🕵️ Корпоративен шпионаж! Губите инвестицията в " + companyNames[i]);
                        investments[player][i] = 0;
                        break;
                    }
                }
                break;
        }

        if (chocolateMoney[player] < 0) chocolateMoney[player] = 0;
    }

    public static void handleInvestSquare(int player) {
        System.out.println("💼 Инвестиционна възможност!");

        // Избираме 3 случайни компании
        int[] availableCompanies = new int[3];
        for (int i = 0; i < 3; i++) {
            availableCompanies[i] = random.nextInt(companyNames.length);
        }

        if (player == 1) { // Бот
            int choice = random.nextInt(4); // 0-2 за компании, 3 за отказ
            if (choice < 3 && chocolateMoney[player] >= minInvestment[availableCompanies[choice]]) {
                int company = availableCompanies[choice];
                int amount = Math.min(chocolateMoney[player] / 3, minInvestment[company] * 2);
                makeInvestment(player, company, amount);
            }
        } else { // Човек
            System.out.println("Инвестиционни възможности:");
            for (int i = 0; i < 3; i++) {
                int company = availableCompanies[i];
                System.out.println("(" + (i+1) + "): " + companyNames[company] +
                        " | мин: " + minInvestment[company] +
                        " | коеф: " + coefficient[company]);
            }
            System.out.println("(N): Не искам да инвестирам");

            String choice = scanner.nextLine().toUpperCase();

            if (choice.matches("[1-3]")) {
                int companyIndex = Integer.parseInt(choice) - 1;
                int company = availableCompanies[companyIndex];

                System.out.println("Колко искате да инвестирате? (мин: " + minInvestment[company] +
                        ", налично: " + chocolateMoney[player] + ")");
                try {
                    int amount = Integer.parseInt(scanner.nextLine());
                    if (amount >= minInvestment[company] && amount <= chocolateMoney[player]) {
                        makeInvestment(player, company, amount);
                    } else {
                        System.out.println("❌ Невалидна сума!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("❌ Невалидно число!");
                }
            }
        }
    }

    public static void makeInvestment(int player, int company, int amount) {
        chocolateMoney[player] -= amount;
        investments[player][company] += amount;
        System.out.println("✅ " + playerNames[player] + " инвестира " + amount +
                " парички в " + companyNames[company]);
    }

    public static void handleChanceSquare(int player) {
        boolean positive = rollDice(10) % 2 == 0;
        int amount = 100 + random.nextInt(300); // 100-400

        if (positive) {
            chocolateMoney[player] += amount;
            System.out.println("🍀 Положителен шанс! " + playerNames[player] +
                    " печели " + amount + " парички!");
        } else {
            chocolateMoney[player] -= amount;
            if (chocolateMoney[player] < 0) chocolateMoney[player] = 0;
            System.out.println("💸 Отрицателен шанс! " + playerNames[player] +
                    " губи " + amount + " парички!");
        }
    }

    public static void handleStealSquare(int player, int position) {
        int stolen = 75 + random.nextInt(150); // 75-225
        chocolateMoney[player] += stolen;
        System.out.println("🦹 " + playerNames[player] + " изпълни зъл план и открадна " +
                stolen + " парички!");
    }

    public static void endCycle() {
        System.out.println("\n🏁 ═══ КРАЙ НА ЦИКЪЛ ═══");

        // Изчисляваме печалби/загуби от инвестиции
        for (int player = 0; player < 2; player++) {
            int totalResult = 0;
            System.out.println("\n📊 Резултати от инвестициите на " + playerNames[player] + ":");

            for (int company = 0; company < companyNames.length; company++) {
                if (investments[player][company] > 0) {
                    int risk = random.nextInt(21) - 10; // -10 до +10
                    int investmentAmount = investments[player][company];

                    if (risk > 0) {
                        int gain = (int)(investmentAmount * coefficient[company]);
                        totalResult += gain;
                        System.out.println("✅ " + companyNames[company] + ": +" + gain + " парички");
                    } else {
                        totalResult -= investmentAmount;
                        System.out.println("❌ " + companyNames[company] + ": -" + investmentAmount + " парички");
                    }

                    investments[player][company] = 0; // Нулираме инвестицията
                }
            }

            chocolateMoney[player] += totalResult;
            if (chocolateMoney[player] < 0) chocolateMoney[player] = 0;

            System.out.println("📈 Общ резултат за " + playerNames[player] + ": " +
                    (totalResult >= 0 ? "+" : "") + totalResult + " парички");
        }
    }

    public static boolean isGameOver() {
        return chocolateMoney[0] <= 0 || chocolateMoney[1] <= 0;
    }

    public static void announceWinner() {
        System.out.println("\n🏆 ═══ КРАЙ НА ИГРАТА ═══");
        System.out.println("Финални резултати:");
        System.out.println(playerNames[0] + ": " + chocolateMoney[0] + " парички");
        System.out.println(playerNames[1] + ": " + chocolateMoney[1] + " парички");

        if (chocolateMoney[0] > chocolateMoney[1]) {
            System.out.println("🎉 " + playerNames[0] + " печели!");
        } else if (chocolateMoney[1] > chocolateMoney[0]) {
            System.out.println("🤖 " + playerNames[1] + " печели!");
        } else {
            System.out.println("🤝 Равенство!");
        }
    }

    public static int rollDice(int sides) {
        return random.nextInt(sides) + 1;
    }
}