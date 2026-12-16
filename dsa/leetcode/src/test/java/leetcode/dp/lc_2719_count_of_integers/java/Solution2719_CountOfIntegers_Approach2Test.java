package leetcode.dp.lc_2719_count_of_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2719_CountOfIntegers_Approach2}.
 * Problem: Count of Integers - https://leetcode.com/problems/count-of-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2719_CountOfIntegers_Approach2Test {

    private final Solution2719_CountOfIntegers_Approach2 solution = new Solution2719_CountOfIntegers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = "1", num2 = "12", min_sum = 1, max_sum = 8
        // Output: 11
        String num1 = "1";
        String num2 = "12";
        int min_sum = 1;
        int max_sum = 8;
        int expected = 11;

        int actual = solution.count(num1, num2, min_sum, max_sum);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = "1", num2 = "5", min_sum = 1, max_sum = 5
        // Output: 5
        String num1 = "1";
        String num2 = "5";
        int min_sum = 1;
        int max_sum = 5;
        int expected = 5;

        int actual = solution.count(num1, num2, min_sum, max_sum);

        assertEquals(expected, actual);
    }
}
