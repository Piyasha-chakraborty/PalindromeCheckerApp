class UseCase8PalindromeCheckerApp {

    static class Node {
        char data;
        Node next;
        Node(char d) {
            data = d;
            next = null;
        }
    }

    static Node createList(String s) {
        Node head = new Node(s.charAt(0));
        Node temp = head;
        for (int i = 1; i < s.length(); i++) {
            temp.next = new Node(s.charAt(i));
            temp = temp.next;
        }
        return head;
    }

    static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    static boolean isPalindrome(String s) {
        Node head = createList(s);

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node secondHalf = reverse(slow);
        Node firstHalf = head;

        while (secondHalf != null) {
            if (firstHalf.data != secondHalf.data)
                return false;
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        return true;
    }

    public static void main(String[] args) {
        String word = "madam";

        System.out.println("Checking word: " + word);

        if (isPalindrome(word))
            System.out.println("Result: It is a Palindrome.");
        else
            System.out.println("Result: Not a Palindrome.");
    }
}