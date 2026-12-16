package leetcode.binary_search.lc_2513_minimize_the_maximum_of_two_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2513_MinimizeTheMaximumOfTwoArrays}.
 * Problem: Minimize the Maximum of Two Arrays - https://leetcode.com/problems/minimize-the-maximum-of-two-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2513_MinimizeTheMaximumOfTwoArraysTest {

    private final Solution2513_MinimizeTheMaximumOfTwoArrays solution = new Solution2513_MinimizeTheMaximumOfTwoArrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  divisor1 = 2, divisor2 = 7, uniqueCnt1 = 1, uniqueCnt2 = 3
        // Output: 4
        int divisor1 = 2;
        int divisor2 = 7;
        int uniqueCnt1 = 1;
        int uniqueCnt2 = 3;
        int expected = 4;

        int actual = solution.minimizeSet(divisor1, divisor2, uniqueCnt1, uniqueCnt2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  divisor1 = 3, divisor2 = 5, uniqueCnt1 = 2, uniqueCnt2 = 1
        // Output: 3
        int divisor1 = 3;
        int divisor2 = 5;
        int uniqueCnt1 = 2;
        int uniqueCnt2 = 1;
        int expected = 3;

        int actual = solution.minimizeSet(divisor1, divisor2, uniqueCnt1, uniqueCnt2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  divisor1 = 2, divisor2 = 4, uniqueCnt1 = 8, uniqueCnt2 = 2
        // Output: 15
        int divisor1 = 2;
        int divisor2 = 4;
        int uniqueCnt1 = 8;
        int uniqueCnt2 = 2;
        int expected = 15;

        int actual = solution.minimizeSet(divisor1, divisor2, uniqueCnt1, uniqueCnt2);

        assertEquals(expected, actual);
    }
}
