package leetcode.strings.lc_2284_sender_with_largest_word_count.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2284_SenderWithLargestWordCount}.
 * Problem: Sender With Largest Word Count - https://leetcode.com/problems/sender-with-largest-word-count/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2284_SenderWithLargestWordCountTest {

    private final Solution2284_SenderWithLargestWordCount solution = new Solution2284_SenderWithLargestWordCount();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  messages = ["Hello userTwooo","Hi userThree","Wonderful day Alice","Nice day userThree"], senders = ["Alice","userTwo","userThree","Alice"]
        // Output: "Alice"
        String[] messages = new String[]{"Hello userTwooo", "Hi userThree", "Wonderful day Alice", "Nice day userThree"};
        String[] senders = new String[]{"Alice", "userTwo", "userThree", "Alice"};
        String expected = "Alice";

        String actual = solution.largestWordCount(messages, senders);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  messages = ["How is leetcode for everyone","Leetcode is useful for practice"], senders = ["Bob","Charlie"]
        // Output: "Charlie"
        String[] messages = new String[]{"How is leetcode for everyone", "Leetcode is useful for practice"};
        String[] senders = new String[]{"Bob", "Charlie"};
        String expected = "Charlie";

        String actual = solution.largestWordCount(messages, senders);

        assertEquals(expected, actual);
    }
}
