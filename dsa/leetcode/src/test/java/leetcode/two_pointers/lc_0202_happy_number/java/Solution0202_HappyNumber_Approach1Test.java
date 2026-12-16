package leetcode.two_pointers.lc_0202_happy_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0202_HappyNumber_Approach1}.
 * Problem: Happy Number - https://leetcode.com/problems/happy-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0202_HappyNumber_Approach1Test {

    private final Solution0202_HappyNumber_Approach1 solution = new Solution0202_HappyNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 19
        // Output: true
        int n = 19;
        boolean expected = true;

        boolean actual = solution.isHappy(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: false
        int n = 2;
        boolean expected = false;

        boolean actual = solution.isHappy(n);

        assertEquals(expected, actual);
    }
}
