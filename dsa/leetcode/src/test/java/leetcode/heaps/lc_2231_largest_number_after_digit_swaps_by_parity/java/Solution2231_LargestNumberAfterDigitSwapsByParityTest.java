package leetcode.heaps.lc_2231_largest_number_after_digit_swaps_by_parity.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2231_LargestNumberAfterDigitSwapsByParity}.
 * Problem: Largest Number After Digit Swaps by Parity - https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2231_LargestNumberAfterDigitSwapsByParityTest {

    private final Solution2231_LargestNumberAfterDigitSwapsByParity solution = new Solution2231_LargestNumberAfterDigitSwapsByParity();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 1234
        // Output: 3412
        int num = 1234;
        int expected = 3412;

        int actual = solution.largestInteger(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 65875
        // Output: 87655
        int num = 65875;
        int expected = 87655;

        int actual = solution.largestInteger(num);

        assertEquals(expected, actual);
    }
}
