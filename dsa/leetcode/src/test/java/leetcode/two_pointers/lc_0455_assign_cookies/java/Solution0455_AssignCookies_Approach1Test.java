package leetcode.two_pointers.lc_0455_assign_cookies.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0455_AssignCookies_Approach1}.
 * Problem: Assign Cookies - https://leetcode.com/problems/assign-cookies/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0455_AssignCookies_Approach1Test {

    private final Solution0455_AssignCookies_Approach1 solution = new Solution0455_AssignCookies_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  g = [1,2,3], s = [1,1]
        // Output: 1
        int[] g = new int[]{1, 2, 3};
        int[] s = new int[]{1, 1};
        int expected = 1;

        int actual = solution.findContentChildren(g, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  g = [1,2], s = [1,2,3]
        // Output: 2
        int[] g = new int[]{1, 2};
        int[] s = new int[]{1, 2, 3};
        int expected = 2;

        int actual = solution.findContentChildren(g, s);

        assertEquals(expected, actual);
    }
}
