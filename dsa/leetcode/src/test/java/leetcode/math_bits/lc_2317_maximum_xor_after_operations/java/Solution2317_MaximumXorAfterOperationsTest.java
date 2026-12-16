package leetcode.math_bits.lc_2317_maximum_xor_after_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2317_MaximumXorAfterOperations}.
 * Problem: Maximum XOR After Operations - https://leetcode.com/problems/maximum-xor-after-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2317_MaximumXorAfterOperationsTest {

    private final Solution2317_MaximumXorAfterOperations solution = new Solution2317_MaximumXorAfterOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,4,6]
        // Output: 7
        int[] nums = new int[]{3, 2, 4, 6};
        int expected = 7;

        int actual = solution.maximumXOR(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,9,2]
        // Output: 11
        int[] nums = new int[]{1, 2, 3, 9, 2};
        int expected = 11;

        int actual = solution.maximumXOR(nums);

        assertEquals(expected, actual);
    }
}
