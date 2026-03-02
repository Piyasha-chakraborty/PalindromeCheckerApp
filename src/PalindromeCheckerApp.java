class UseCase9PalindromeCheckerApp {

    static boolean isPalindrome(String s, int start, int end) {

        if (start >= end)
            return true;

        if (s.charAt(start) != s.charAt(end))
            return false;

        return isPalindrome(s, start + 1, end - 1);
    }

    public static void main(String[] args) {

        String word = "madam";

        System.out.println("Checking word: " + word);

        if (isPalindrome(word, 0, word.length() - 1))
            System.out.println("Result: It is a Palindrome.");
        else
            System.out.println("Result: Not a Palindrome.");
    }
}