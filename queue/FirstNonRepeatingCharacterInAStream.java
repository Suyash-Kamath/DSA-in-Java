
import java.util.*;

public class FirstNonRepeatingCharacterInAStream {

    // Stores the frequency of each lowercase English character.
    static int[] freq = new int[26];

    // Maintains potential non-repeating characters in arrival order.
    static Deque<Character> dq = new ArrayDeque<>();

    public static void addChar(char ch) {

        // Step 1: Update the frequency of the incoming character.
        freq[ch - 'a']++;

        // Step 2: Add the incoming character to the rear of the queue.
        dq.offer(ch);

        // Step 3: Remove characters from the front that are no longer
        // candidates for the first non-repeating character.
        while (!dq.isEmpty() && freq[dq.peek() - 'a'] > 1) {
            dq.poll();
        }
    }

    public static char getFirstNonRepeating() {

        // The front of the queue is always the first non-repeating character.
        // If the queue is empty, no non-repeating character exists.
        return dq.isEmpty() ? '_' : dq.peek();
    }

    public static void main(String[] args) {

        String stream = "aabc";

        for (char ch : stream.toCharArray()) {
            addChar(ch);

            System.out.println(
                "After adding '" + ch + "' -> " + getFirstNonRepeating()
            );
        }
    }
}
