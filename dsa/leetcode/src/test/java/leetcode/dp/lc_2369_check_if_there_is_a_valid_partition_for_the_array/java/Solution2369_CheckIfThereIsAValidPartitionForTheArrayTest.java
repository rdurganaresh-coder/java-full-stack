package leetcode.dp.lc_2369_check_if_there_is_a_valid_partition_for_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2369_CheckIfThereIsAValidPartitionForTheArray}.
 * Problem: Check if There is a Valid Partition For The Array - https://leetcode.com/problems/check-if-there-is-a-valid-partition-for-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2369_CheckIfThereIsAValidPartitionForTheArrayTest {

    private final Solution2369_CheckIfThereIsAValidPartitionForTheArray solution = new Solution2369_CheckIfThereIsAValidPartitionForTheArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,4,4,5,6]
        // Output: true
        int[] nums = new int[]{4, 4, 4, 5, 6};
        boolean expected = true;

        boolean actual = solution.validPartition(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,2]
        // Output: false
        int[] nums = new int[]{1, 1, 1, 2};
        boolean expected = false;

        boolean actual = solution.validPartition(nums);

        assertEquals(expected, actual);
    }
}
