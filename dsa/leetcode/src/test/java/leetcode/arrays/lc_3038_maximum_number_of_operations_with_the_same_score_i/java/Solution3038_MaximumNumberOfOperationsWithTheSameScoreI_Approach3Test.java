package leetcode.arrays.lc_3038_maximum_number_of_operations_with_the_same_score_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3}.
 * Problem: Maximum Number of Operations With the Same Score I - https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3Test {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,1,4,5]
        // Output: 2
        int[] nums = new int[]{3, 2, 1, 4, 5};
        int expected = 2;

        int actual = Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3.maxOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5,3,3,4,1,3,2,2,3]
        // Output: 2
        int[] nums = new int[]{1, 5, 3, 3, 4, 1, 3, 2, 2, 3};
        int expected = 2;

        int actual = Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3.maxOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,3]
        // Output: 1
        int[] nums = new int[]{5, 3};
        int expected = 1;

        int actual = Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach3.maxOperations(nums);

        assertEquals(expected, actual);
    }
}
