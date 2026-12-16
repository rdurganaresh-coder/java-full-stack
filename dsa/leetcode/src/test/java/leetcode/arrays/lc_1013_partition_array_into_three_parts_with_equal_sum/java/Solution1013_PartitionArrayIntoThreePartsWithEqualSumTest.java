package leetcode.arrays.lc_1013_partition_array_into_three_parts_with_equal_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1013_PartitionArrayIntoThreePartsWithEqualSum}.
 * Problem: Partition Array Into Three Parts With Equal Sum - https://leetcode.com/problems/partition-array-into-three-parts-with-equal-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1013_PartitionArrayIntoThreePartsWithEqualSumTest {

    private final Solution1013_PartitionArrayIntoThreePartsWithEqualSum solution = new Solution1013_PartitionArrayIntoThreePartsWithEqualSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [0,2,1,-6,6,-7,9,1,2,0,1]
        // Output: true
        int[] arr = new int[]{0, 2, 1, -6, 6, -7, 9, 1, 2, 0, 1};
        boolean expected = true;

        boolean actual = solution.canThreePartsEqualSum(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [0,2,1,-6,6,7,9,-1,2,0,1]
        // Output: false
        int[] arr = new int[]{0, 2, 1, -6, 6, 7, 9, -1, 2, 0, 1};
        boolean expected = false;

        boolean actual = solution.canThreePartsEqualSum(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [3,3,6,5,-2,2,5,1,-9,4]
        // Output: true
        int[] arr = new int[]{3, 3, 6, 5, -2, 2, 5, 1, -9, 4};
        boolean expected = true;

        boolean actual = solution.canThreePartsEqualSum(arr);

        assertEquals(expected, actual);
    }
}
