package leetcode.arrays.lc_2094_finding_3_digit_even_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2094_Finding3DigitEvenNumbers_Approach1}.
 * Problem: Finding 3-Digit Even Numbers - https://leetcode.com/problems/finding-3-digit-even-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2094_Finding3DigitEvenNumbers_Approach1Test {

    private final Solution2094_Finding3DigitEvenNumbers_Approach1 solution = new Solution2094_Finding3DigitEvenNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  digits = [2,1,3,0]
        // Output: [102,120,130,132,210,230,302,310,312,320]
        int[] digits = new int[]{2, 1, 3, 0};
        int[] expected = new int[]{102, 120, 130, 132, 210, 230, 302, 310, 312, 320};

        int[] actual = solution.findEvenNumbers(digits);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  digits = [2,2,8,8,2]
        // Output: [222,228,282,288,822,828,882]
        int[] digits = new int[]{2, 2, 8, 8, 2};
        int[] expected = new int[]{222, 228, 282, 288, 822, 828, 882};

        int[] actual = solution.findEvenNumbers(digits);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  digits = [3,7,5]
        // Output: []
        int[] digits = new int[]{3, 7, 5};
        int[] expected = new int[]{};

        int[] actual = solution.findEvenNumbers(digits);

        assertArrayEquals(expected, actual);
    }
}
