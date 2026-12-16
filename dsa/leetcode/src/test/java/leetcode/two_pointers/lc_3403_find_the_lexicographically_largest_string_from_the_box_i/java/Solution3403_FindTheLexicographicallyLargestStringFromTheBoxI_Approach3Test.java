package leetcode.two_pointers.lc_3403_find_the_lexicographically_largest_string_from_the_box_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3}.
 * Problem: Find the Lexicographically Largest String From the Box I - https://leetcode.com/problems/find-the-lexicographically-largest-string-from-the-box-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3Test {

    private final Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3 solution = new Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "dbca", numFriends = 2
        // Output: "dbc"
        String word = "dbca";
        int numFriends = 2;
        String expected = "dbc";

        String actual = solution.answerString(word, numFriends);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "gggg", numFriends = 4
        // Output: "g"
        String word = "gggg";
        int numFriends = 4;
        String expected = "g";

        String actual = solution.answerString(word, numFriends);

        assertEquals(expected, actual);
    }
}
