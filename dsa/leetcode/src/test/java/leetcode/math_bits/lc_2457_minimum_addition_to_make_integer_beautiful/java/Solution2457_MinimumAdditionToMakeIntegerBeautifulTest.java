package leetcode.math_bits.lc_2457_minimum_addition_to_make_integer_beautiful.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2457_MinimumAdditionToMakeIntegerBeautiful}.
 * Problem: Minimum Addition to Make Integer Beautiful - https://leetcode.com/problems/minimum-addition-to-make-integer-beautiful/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2457_MinimumAdditionToMakeIntegerBeautifulTest {

    private final Solution2457_MinimumAdditionToMakeIntegerBeautiful solution = new Solution2457_MinimumAdditionToMakeIntegerBeautiful();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 16, target = 6
        // Output: 4
        long n = 16L;
        int target = 6;
        long expected = 4L;

        long actual = solution.makeIntegerBeautiful(n, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 467, target = 6
        // Output: 33
        long n = 467L;
        int target = 6;
        long expected = 33L;

        long actual = solution.makeIntegerBeautiful(n, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1, target = 1
        // Output: 0
        long n = 1L;
        int target = 1;
        long expected = 0L;

        long actual = solution.makeIntegerBeautiful(n, target);

        assertEquals(expected, actual);
    }
}
