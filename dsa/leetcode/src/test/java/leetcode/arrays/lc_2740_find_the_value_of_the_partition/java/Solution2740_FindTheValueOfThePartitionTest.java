package leetcode.arrays.lc_2740_find_the_value_of_the_partition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2740_FindTheValueOfThePartition}.
 * Problem: Find the Value of the Partition - https://leetcode.com/problems/find-the-value-of-the-partition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2740_FindTheValueOfThePartitionTest {

    private final Solution2740_FindTheValueOfThePartition solution = new Solution2740_FindTheValueOfThePartition();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,4]
        // Output: 1
        int[] nums = new int[]{1, 3, 2, 4};
        int expected = 1;

        int actual = solution.findValueOfPartition(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [100,1,10]
        // Output: 9
        int[] nums = new int[]{100, 1, 10};
        int expected = 9;

        int actual = solution.findValueOfPartition(nums);

        assertEquals(expected, actual);
    }
}
