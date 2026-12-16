package leetcode.strings.lc_0748_shortest_completing_word.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0748_ShortestCompletingWord}.
 * Problem: Shortest Completing Word - https://leetcode.com/problems/shortest-completing-word/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0748_ShortestCompletingWordTest {

    private final Solution0748_ShortestCompletingWord solution = new Solution0748_ShortestCompletingWord();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  licensePlate = "1s3 PSt", words = ["step","steps","stripe","stepple"]
        // Output: "steps"
        String licensePlate = "1s3 PSt";
        String[] words = new String[]{"step", "steps", "stripe", "stepple"};
        String expected = "steps";

        String actual = solution.shortestCompletingWord(licensePlate, words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  licensePlate = "1s3 456", words = ["looks","pest","stew","show"]
        // Output: "pest"
        String licensePlate = "1s3 456";
        String[] words = new String[]{"looks", "pest", "stew", "show"};
        String expected = "pest";

        String actual = solution.shortestCompletingWord(licensePlate, words);

        assertEquals(expected, actual);
    }
}
