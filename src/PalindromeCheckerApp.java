interface PalindromeStrategy {
    boolean isPalindrome(String input);
}

class StackStrategy implements PalindromeStrategy {
    public boolean isPalindrome(String input) {
        java.util.Stack<Character> stack = new java.util.Stack<>();
        for (char c : input.toCharArray())
            stack.push(c);

        String reversed = "";
        while (!stack.isEmpty())
            reversed += stack.pop();

        return input.equals(reversed);
    }
}

class DequeStrategy implements PalindromeStrategy {
    public boolean isPalindrome(String input) {
        java.util.Deque<Character> deque = new java.util.ArrayDeque<>();

        for (char c : input.toCharArray())
            deque.add(c);

        while (deque.size() > 1)
            if (!deque.removeFirst().equals(deque.removeLast()))
                return false;

        return true;
    }
}

class PalindromeContext {
    private PalindromeStrategy strategy;

    public PalindromeContext(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean execute(String input) {
        return strategy.isPalindrome(input);
    }
}

public class PalindromeCheckerApp {
    public static void main(String[] args) {

        String word = "madam";

        PalindromeContext context = new PalindromeContext(new StackStrategy());
        System.out.println("Stack Strategy Result: " + context.execute(word));

        context.setStrategy(new DequeStrategy());
        System.out.println("Deque Strategy Result: " + context.execute(word));
    }
}