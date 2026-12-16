package leetcode.math_bits.lc_0982_triples_with_bitwise_and_equal_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0982_TriplesWithBitwiseAndEqualToZero}.
 * Problem: Triples with Bitwise AND Equal To Zero - https://leetcode.com/problems/triples-with-bitwise-and-equal-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0982_TriplesWithBitwiseAndEqualToZeroTest {

    private final Solution0982_TriplesWithBitwiseAndEqualToZero solution = new Solution0982_TriplesWithBitwiseAndEqualToZero();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3]
        // Output: 12
        int[] nums = new int[]{2, 1, 3};
        int expected = 12;

        int actual = solution.countTriplets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,0]
        // Output: 27
        int[] nums = new int[]{0, 0, 0};
        int expected = 27;

        int actual = solution.countTriplets(nums);

        assertEquals(expected, actual);
    }
}
