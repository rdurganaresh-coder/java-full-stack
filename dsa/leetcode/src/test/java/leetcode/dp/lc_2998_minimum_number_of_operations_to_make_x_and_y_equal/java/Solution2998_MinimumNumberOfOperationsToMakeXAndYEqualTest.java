package leetcode.dp.lc_2998_minimum_number_of_operations_to_make_x_and_y_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2998_MinimumNumberOfOperationsToMakeXAndYEqual}.
 * Problem: Minimum Number of Operations to Make X and Y Equal - https://leetcode.com/problems/minimum-number-of-operations-to-make-x-and-y-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2998_MinimumNumberOfOperationsToMakeXAndYEqualTest {

    private final Solution2998_MinimumNumberOfOperationsToMakeXAndYEqual solution = new Solution2998_MinimumNumberOfOperationsToMakeXAndYEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 26, y = 1
        // Output: 3
        int x = 26;
        int y = 1;
        int expected = 3;

        int actual = solution.minimumOperationsToMakeEqual(x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 54, y = 2
        // Output: 4
        int x = 54;
        int y = 2;
        int expected = 4;

        int actual = solution.minimumOperationsToMakeEqual(x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  x = 25, y = 30
        // Output: 5
        int x = 25;
        int y = 30;
        int expected = 5;

        int actual = solution.minimumOperationsToMakeEqual(x, y);

        assertEquals(expected, actual);
    }
}
