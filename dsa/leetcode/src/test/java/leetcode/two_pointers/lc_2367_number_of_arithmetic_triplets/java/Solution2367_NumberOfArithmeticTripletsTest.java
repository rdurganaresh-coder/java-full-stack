package leetcode.two_pointers.lc_2367_number_of_arithmetic_triplets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2367_NumberOfArithmeticTriplets}.
 * Problem: Number of Arithmetic Triplets - https://leetcode.com/problems/number-of-arithmetic-triplets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2367_NumberOfArithmeticTripletsTest {

    private final Solution2367_NumberOfArithmeticTriplets solution = new Solution2367_NumberOfArithmeticTriplets();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,4,6,7,10], diff = 3
        // Output: 2
        int[] nums = new int[]{0, 1, 4, 6, 7, 10};
        int diff = 3;
        int expected = 2;

        int actual = solution.arithmeticTriplets(nums, diff);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,5,6,7,8,9], diff = 2
        // Output: 2
        int[] nums = new int[]{4, 5, 6, 7, 8, 9};
        int diff = 2;
        int expected = 2;

        int actual = solution.arithmeticTriplets(nums, diff);

        assertEquals(expected, actual);
    }
}
