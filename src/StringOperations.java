// Q.1

import java.util.Scanner;
import java.lang.StringBuilder;
public class StringOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the main string:");
        String mainStr = scanner.nextLine();
        System.out.println("Enter a character to check for (case-sensitive):");
        char charToCheck = scanner.next().charAt(0);
        scanner.nextLine();
        String upperCaseStr = mainStr.toUpperCase();
        String lowerCaseStr = mainStr.toLowerCase();
        System.out.println("\ni) Case Changed:");
        System.out.println("   Uppercase: " + upperCaseStr);
        System.out.println("   Lowercase: " + lowerCaseStr);
        System.out.println("\nii) Reversed String:");
        String reversedWithoutFunc = reverseStringWithoutFunction(mainStr);
        System.out.println("   a) Without function: " + reversedWithoutFunc);

        String reversedWithFunc = new StringBuilder(mainStr).reverse().toString();
        System.out.println("   b) With function: " + reversedWithFunc);

        System.out.println("\niii) Comparing Two Strings:");
        System.out.println("   Enter a second string for comparison:");
        String secondStr = scanner.nextLine();
        System.out.println("   Using equals() method: " + mainStr.equals(secondStr));
        System.out.println("   Using equalsIgnoreCase() method: " + mainStr.equalsIgnoreCase(secondStr));
        System.out.println("\niv) Inserting a String:");
        System.out.println("   Enter the string to insert:");
        String insertStr = scanner.nextLine();
        System.out.println("   Enter the index to insert at:");
        int index = scanner.nextInt();
        scanner.nextLine();
        String insertedStr = insertString(mainStr, insertStr, index);
        System.out.println("   Resulting string: " + insertedStr);
        System.out.println("\nvi) Character Presence and Position:");
        int position = mainStr.indexOf(charToCheck);
        if (position != -1) {
            System.out.println("   Character '" + charToCheck + "' found at index: " + position);
        } else {
            System.out.println("   Character '" + charToCheck + "' not found in the string.");
        }
        System.out.println("\nvii) Palindrome Check:");
        boolean isPalindrome = checkPalindrome(mainStr);
        System.out.println("   Is the string a palindrome? " + isPalindrome);
        System.out.println("\nviii) Word, Vowel, and Consonant Count:");
        countWordsVowelsConsonants(mainStr);
        scanner.close();
    }
    public static String reverseStringWithoutFunction(String str) {
        char[] charArray = str.toCharArray();
        int left = 0;
        int right = charArray.length - 1;
        while (left < right) {
            char temp = charArray[left];
            charArray[left] = charArray[right];
            charArray[right] = temp;
            left++;
            right--;
        }
        return new String(charArray);
    }
    public static String insertString(String original, String toInsert, int index) {
        if (index < 0 || index > original.length()) {
            System.out.println("Invalid index for insertion.");
            return original;
        }
        String start = original.substring(0, index);
        String end = original.substring(index);
        return start + toInsert + end;
    }
    public static boolean checkPalindrome(String str) {
        // Normalize the string for a proper palindrome check (remove spaces/punctuation, convert to lowercase)
        String cleanStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reversedCleanStr = new StringBuilder(cleanStr).reverse().toString();
        return cleanStr.equals(reversedCleanStr);
    }
    public static void countWordsVowelsConsonants(String str) {
        int words = 0;
        int vowels = 0;
        int consonants = 0;
        String[] wordArray = str.trim().split("\\s+");
        if (wordArray.length > 0 && !wordArray[0].isEmpty()) {
            words = wordArray.length;
        }
        String lowerStr = str.toLowerCase();
        for (int i = 0; i < lowerStr.length(); i++) {
            char ch = lowerStr.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("   Words: " + words);
        System.out.println("   Vowels: " + vowels);
        System.out.println("   Consonants: " + consonants);
    }
}
