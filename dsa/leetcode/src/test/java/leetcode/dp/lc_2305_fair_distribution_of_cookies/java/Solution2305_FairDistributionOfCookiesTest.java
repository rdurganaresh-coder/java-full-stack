package leetcode.dp.lc_2305_fair_distribution_of_cookies.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2305_FairDistributionOfCookies}.
 * Problem: Fair Distribution of Cookies - https://leetcode.com/problems/fair-distribution-of-cookies/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2305_FairDistributionOfCookiesTest {

    private final Solution2305_FairDistributionOfCookies solution = new Solution2305_FairDistributionOfCookies();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cookies = [8,15,10,20,8], k = 2
        // Output: 31
        int[] cookies = new int[]{8, 15, 10, 20, 8};
        int k = 2;
        int expected = 31;

        int actual = solution.distributeCookies(cookies, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cookies = [6,1,3,2,2,4,1,2], k = 3
        // Output: 7
        int[] cookies = new int[]{6, 1, 3, 2, 2, 4, 1, 2};
        int k = 3;
        int expected = 7;

        int actual = solution.distributeCookies(cookies, k);

        assertEquals(expected, actual);
    }
}
