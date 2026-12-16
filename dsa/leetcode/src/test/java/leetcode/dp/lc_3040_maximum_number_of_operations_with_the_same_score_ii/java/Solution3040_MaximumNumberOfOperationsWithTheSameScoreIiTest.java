package leetcode.dp.lc_3040_maximum_number_of_operations_with_the_same_score_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3040_MaximumNumberOfOperationsWithTheSameScoreIi}.
 * Problem: Maximum Number of Operations With the Same Score II - https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3040_MaximumNumberOfOperationsWithTheSameScoreIiTest {

    private final Solution3040_MaximumNumberOfOperationsWithTheSameScoreIi solution = new Solution3040_MaximumNumberOfOperationsWithTheSameScoreIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,1,2,3,4]
        // Output: 3
        int[] nums = new int[]{3, 2, 1, 2, 3, 4};
        int expected = 3;

        int actual = solution.maxOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,2,6,1,4]
        // Output: 2
        int[] nums = new int[]{3, 2, 6, 1, 4};
        int expected = 2;

        int actual = solution.maxOperations(nums);

        assertEquals(expected, actual);
    }
}
