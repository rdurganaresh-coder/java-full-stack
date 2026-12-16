package leetcode.heaps.lc_2593_find_score_of_an_array_after_marking_all_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3}.
 * Problem: Find Score of an Array After Marking All Elements - https://leetcode.com/problems/find-score-of-an-array-after-marking-all-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3Test {

    private final Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3 solution = new Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3,4,5,2]
        // Output: 7
        int[] numbers = new int[]{2, 1, 3, 4, 5, 2};
        long expected = 7L;

        long actual = solution.findScore(numbers);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,5,1,3,2]
        // Output: 5
        int[] numbers = new int[]{2, 3, 5, 1, 3, 2};
        long expected = 5L;

        long actual = solution.findScore(numbers);

        assertEquals(expected, actual);
    }
}
