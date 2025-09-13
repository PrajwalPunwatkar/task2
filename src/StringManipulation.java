import java.util.Scanner;

public class StringManipulation {

    // Method to reverse a string
    public static String reverseString(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    // Method to count vowels and consonants
    public static void countVowelsAndConsonants(String input) {
        int vowels = 0;
        int consonants = 0;

        String str = input.toLowerCase();

        for (char ch : str.toCharArray()) {
            if (Character.isLetter(ch)) {
                if ("aeiou".indexOf(ch) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }

    // Method to check if string is palindrome
    public static boolean isPalindrome(String input) {
        String reversed = reverseString(input);
        return input.equalsIgnoreCase(reversed);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take user input
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Reverse string
        String reversed = reverseString(input);
        System.out.println("Reversed String: " + reversed);

        // Count vowels and consonants
        countVowelsAndConsonants(input);

        // Check palindrome
        if (isPalindrome(input)) {
            System.out.println("The string is a Palindrome ✅");
        } else {
            System.out.println("The string is NOT a Palindrome ❌");
        }

        sc.close();
    }
}
