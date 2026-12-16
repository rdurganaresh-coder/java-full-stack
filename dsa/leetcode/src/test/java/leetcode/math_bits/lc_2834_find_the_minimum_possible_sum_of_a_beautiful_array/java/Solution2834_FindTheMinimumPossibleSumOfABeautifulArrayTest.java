package leetcode.math_bits.lc_2834_find_the_minimum_possible_sum_of_a_beautiful_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2834_FindTheMinimumPossibleSumOfABeautifulArray}.
 * Problem: Find the Minimum Possible Sum of a Beautiful Array - https://leetcode.com/problems/find-the-minimum-possible-sum-of-a-beautiful-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2834_FindTheMinimumPossibleSumOfABeautifulArrayTest {

    private final Solution2834_FindTheMinimumPossibleSumOfABeautifulArray solution = new Solution2834_FindTheMinimumPossibleSumOfABeautifulArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, target = 3
        // Output: 4
        int n = 2;
        int target = 3;
        int expected = 4;

        int actual = solution.minimumPossibleSum(n, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, target = 3
        // Output: 8
        int n = 3;
        int target = 3;
        int expected = 8;

        int actual = solution.minimumPossibleSum(n, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1, target = 1
        // Output: 1
        int n = 1;
        int target = 1;
        int expected = 1;

        int actual = solution.minimumPossibleSum(n, target);

        assertEquals(expected, actual);
    }
}
