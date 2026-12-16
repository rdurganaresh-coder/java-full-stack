package leetcode.math_bits.lc_2443_sum_of_number_and_its_reverse.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2443_SumOfNumberAndItsReverse}.
 * Problem: Sum of Number and Its Reverse - https://leetcode.com/problems/sum-of-number-and-its-reverse/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2443_SumOfNumberAndItsReverseTest {

    private final Solution2443_SumOfNumberAndItsReverse solution = new Solution2443_SumOfNumberAndItsReverse();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 443
        // Output: true
        int num = 443;
        boolean expected = true;

        boolean actual = solution.sumOfNumberAndReverse(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 63
        // Output: false
        int num = 63;
        boolean expected = false;

        boolean actual = solution.sumOfNumberAndReverse(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 181
        // Output: true
        int num = 181;
        boolean expected = true;

        boolean actual = solution.sumOfNumberAndReverse(num);

        assertEquals(expected, actual);
    }
}
