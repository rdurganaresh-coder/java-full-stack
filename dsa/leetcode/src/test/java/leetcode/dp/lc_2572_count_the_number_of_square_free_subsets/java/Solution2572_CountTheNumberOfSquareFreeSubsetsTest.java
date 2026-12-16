package leetcode.dp.lc_2572_count_the_number_of_square_free_subsets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2572_CountTheNumberOfSquareFreeSubsets}.
 * Problem: Count the Number of Square-Free Subsets - https://leetcode.com/problems/count-the-number-of-square-free-subsets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2572_CountTheNumberOfSquareFreeSubsetsTest {

    private final Solution2572_CountTheNumberOfSquareFreeSubsets solution = new Solution2572_CountTheNumberOfSquareFreeSubsets();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,4,5]
        // Output: 3
        int[] nums = new int[]{3, 4, 4, 5};
        int expected = 3;

        int actual = solution.squareFreeSubsets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1]
        // Output: 1
        int[] nums = new int[]{1};
        int expected = 1;

        int actual = solution.squareFreeSubsets(nums);

        assertEquals(expected, actual);
    }
}
