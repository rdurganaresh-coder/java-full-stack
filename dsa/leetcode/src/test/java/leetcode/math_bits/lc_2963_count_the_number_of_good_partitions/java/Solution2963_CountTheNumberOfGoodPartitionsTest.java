package leetcode.math_bits.lc_2963_count_the_number_of_good_partitions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2963_CountTheNumberOfGoodPartitions}.
 * Problem: Count the Number of Good Partitions - https://leetcode.com/problems/count-the-number-of-good-partitions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2963_CountTheNumberOfGoodPartitionsTest {

    private final Solution2963_CountTheNumberOfGoodPartitions solution = new Solution2963_CountTheNumberOfGoodPartitions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 8
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 8;

        int actual = solution.numberOfGoodPartitions(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1]
        // Output: 1
        int[] nums = new int[]{1, 1, 1, 1};
        int expected = 1;

        int actual = solution.numberOfGoodPartitions(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,1,3]
        // Output: 2
        int[] nums = new int[]{1, 2, 1, 3};
        int expected = 2;

        int actual = solution.numberOfGoodPartitions(nums);

        assertEquals(expected, actual);
    }
}
