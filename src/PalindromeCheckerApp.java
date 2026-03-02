public class PalindromeCheckerApp  {

    public static void main(String[] args) {

        String original = "Madam In Eden";

        System.out.println("Original Input : " + original);

        // Step 1: Normalize string (remove spaces and convert to lowercase)
        String normalized = original.replaceAll("\\s+", "").toLowerCase();

        System.out.println("Normalized Input : " + normalized);

        // Step 2: Reverse normalized string
        String reversed = "";

        for (int i = normalized.length() - 1; i >= 0; i--) {
            reversed += normalized.charAt(i);
        }

        // Step 3: Compare
        if (normalized.equals(reversed)) {
            System.out.println("Result: It is a Palindrome (Ignoring case & spaces).");
        } else {
            System.out.println("Result: Not a Palindrome.");
        }
    }
}