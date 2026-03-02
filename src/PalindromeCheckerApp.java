public class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "level";
        String reversed = "";

        // Reverse string using loop
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }

        System.out.println("Original word: " + word);
        System.out.println("Reversed word: " + reversed);

        if (word.equals(reversed)) {
            System.out.println("Result: It is a Palindrome.");
        } else {
            System.out.println("Result: Not a Palindrome.");
        }
    }
}