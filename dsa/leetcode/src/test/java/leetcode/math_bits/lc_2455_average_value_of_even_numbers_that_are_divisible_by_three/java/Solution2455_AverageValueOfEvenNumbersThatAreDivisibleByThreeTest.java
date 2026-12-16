package leetcode.math_bits.lc_2455_average_value_of_even_numbers_that_are_divisible_by_three.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree}.
 * Problem: Average Value of Even Numbers That Are Divisible by Three - https://leetcode.com/problems/average-value-of-even-numbers-that-are-divisible-by-three/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThreeTest {

    private final Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree solution = new Solution2455_AverageValueOfEvenNumbersThatAreDivisibleByThree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,6,10,12,15]
        // Output: 9
        int[] nums = new int[]{1, 3, 6, 10, 12, 15};
        int expected = 9;

        int actual = solution.averageValue(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,4,7,10]
        // Output: 0
        int[] nums = new int[]{1, 2, 4, 7, 10};
        int expected = 0;

        int actual = solution.averageValue(nums);

        assertEquals(expected, actual);
    }
}
