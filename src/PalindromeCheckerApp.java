import java.util.ArrayDeque;
import java.util.Deque;

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "madam";
        Deque<Character> deque = new ArrayDeque<>();

        // insert characters into deque
        for (char c : word.toCharArray()) {
            deque.addLast(c);
        }

        boolean isPalindrome = true;

        // compare front and rear
        while (deque.size() > 1) {
            char front = deque.removeFirst();
            char rear = deque.removeLast();

            if (front != rear) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Checking word: " + word);

        if (isPalindrome)
            System.out.println("Result: It is a Palindrome.");
        else
            System.out.println("Result: Not a Palindrome.");
    }
}