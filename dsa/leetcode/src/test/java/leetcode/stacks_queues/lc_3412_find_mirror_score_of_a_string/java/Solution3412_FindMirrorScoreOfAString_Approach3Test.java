package leetcode.stacks_queues.lc_3412_find_mirror_score_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3412_FindMirrorScoreOfAString_Approach3}.
 * Problem: Find Mirror Score of a String - https://leetcode.com/problems/find-mirror-score-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3412_FindMirrorScoreOfAString_Approach3Test {

    private final Solution3412_FindMirrorScoreOfAString_Approach3 solution = new Solution3412_FindMirrorScoreOfAString_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aczzx"
        // Output: 5
        String str = "aczzx";
        long expected = 5L;

        long actual = solution.calculateScore(str);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcdef"
        // Output: 0
        String str = "abcdef";
        long expected = 0L;

        long actual = solution.calculateScore(str);

        assertEquals(expected, actual);
    }
}
