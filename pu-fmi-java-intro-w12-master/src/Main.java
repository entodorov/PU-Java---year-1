import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String[] latin = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n",
                "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
        String[] morzhian = {"@(", "!@", "(", "@!", "(-", "!-", "&", "!%", "!", ".!", "!<", "!!",
                "^^", "%", "()", "!^@", "!.@", "@<", ")(", "/_", "^>", "<!>", "><", "<>", ".=.", "#$"};

        String message = sc.nextLine();
        String newMessage = "";
        int spaceCounter = 0;
        int totalCharCount = 0;
        int upperCaseCounter = 0;
        for (int i = 0; i < message.length(); i++) {
            boolean isUpper = Character.isUpperCase(message.charAt(i));
            boolean isFirstChar = i == 0 || message.charAt(i - 1) == ' ';
            if (isUpper && isFirstChar) {
                int currLen = 0;
                while (i + currLen < message.length() && Character.isUpperCase(message.charAt(i + currLen))) {
                    currLen++;
                }
                boolean lastChar = (i + currLen == message.length()) ||
                        (i + currLen < message.length() && message.charAt(i + currLen) == ' ' || message.charAt(i + currLen) == '.');
                if (currLen > 1 && currLen < 5 && lastChar) {
                    newMessage = newMessage + message.substring(i, i + currLen);
                    if (i + currLen < message.length() && message.charAt(i + currLen) == '.') {
                        i = i + currLen;
                    } else {
                        i = i + currLen - 1;
                    }
                }
            }
            if (Character.isLetter(message.charAt(i))) {
                totalCharCount++;
                for (int j = 0; j < latin.length; j++) {
                    if (Character.toLowerCase(message.charAt(i)) == latin[j].charAt(0)) {
                        String morzhianLetter = morzhian[j];
                        if (Character.isUpperCase(message.charAt(i))) {
                            upperCaseCounter++;
                            if (totalCharCount % 2 == 0) {
                                morzhianLetter = "[" + morzhianLetter + "]";
                            } else {
                                morzhianLetter = "{" + morzhianLetter + "}";
                            }
                            if (hasMoreSentences(message)) {
                                morzhianLetter = morzhianLetter + "[(" + upperCaseCounter + ")]";
                            }
                        }
                        newMessage = newMessage + morzhianLetter;
                        break;
                    }
                }
            } else if (message.charAt(i) == '.') {
                if (hasMoreSentences(message)) {
                    newMessage = newMessage + "|...|";
                }
                spaceCounter = 0;
            } else if (message.charAt(i) == '?') {
                newMessage = newMessage + "$$$";
                spaceCounter = 0;
            } else if (message.charAt(i) == ' ') {
                int prev = i - 1;
                while (prev >= 0 && message.charAt(prev) == ' ') prev--;
                if (prev >= 0 && message.charAt(prev) == '.' && hasMoreSentences(message)) {
                    continue;
                }
                spaceCounter++;
                if (spaceCounter % 2 == 0) {
                    newMessage = newMessage + "___";
                } else {
                    newMessage = newMessage + "***";
                }
            } else {
                newMessage = newMessage + message.charAt(i);
            }
        }
        System.out.println("The new message is: " + newMessage);
    }

    public static boolean hasMoreSentences(String message) {
        int count = 0;
        for (int i = 0; i < message.length(); i++) {
            if (message.charAt(i) == '.') count++;
        }
        if (count >= 2) {
            return true;
        }
        else {
            return false;
        }
    }
}
