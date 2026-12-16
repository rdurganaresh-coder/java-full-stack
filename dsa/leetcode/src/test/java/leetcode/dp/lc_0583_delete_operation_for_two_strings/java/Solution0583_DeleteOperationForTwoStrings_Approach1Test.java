package leetcode.dp.lc_0583_delete_operation_for_two_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0583_DeleteOperationForTwoStrings_Approach1}.
 * Problem: Delete Operation for Two Strings - https://leetcode.com/problems/delete-operation-for-two-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0583_DeleteOperationForTwoStrings_Approach1Test {

    private final Solution0583_DeleteOperationForTwoStrings_Approach1 solution = new Solution0583_DeleteOperationForTwoStrings_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "sea", word2 = "eat"
        // Output: 2
        String word1 = "sea";
        String word2 = "eat";
        int expected = 2;

        int actual = solution.minDistance(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "leetcode", word2 = "etco"
        // Output: 4
        String word1 = "leetcode";
        String word2 = "etco";
        int expected = 4;

        int actual = solution.minDistance(word1, word2);

        assertEquals(expected, actual);
    }
}
