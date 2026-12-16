package leetcode.math_bits.lc_2306_naming_a_company.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2306_NamingACompany}.
 * Problem: Naming a Company - https://leetcode.com/problems/naming-a-company/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2306_NamingACompanyTest {

    private final Solution2306_NamingACompany solution = new Solution2306_NamingACompany();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ideas = ["coffee","donuts","time","toffee"]
        // Output: 6
        String[] ideas = new String[]{"coffee", "donuts", "time", "toffee"};
        long expected = 6L;

        long actual = solution.distinctNames(ideas);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ideas = ["lack","back"]
        // Output: 0
        String[] ideas = new String[]{"lack", "back"};
        long expected = 0L;

        long actual = solution.distinctNames(ideas);

        assertEquals(expected, actual);
    }
}
