package leetcode.two_pointers.lc_0165_compare_version_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0165_CompareVersionNumbers_Approach3}.
 * Problem: Compare Version Numbers - https://leetcode.com/problems/compare-version-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0165_CompareVersionNumbers_Approach3Test {

    private final Solution0165_CompareVersionNumbers_Approach3 solution = new Solution0165_CompareVersionNumbers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  version1 = "1.2", version2 = "1.10"
        // Output: -1
        String version1 = "1.2";
        String version2 = "1.10";
        int expected = -1;

        int actual = solution.compareVersion(version1, version2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  version1 = "1.01", version2 = "1.001"
        // Output: 0
        String version1 = "1.01";
        String version2 = "1.001";
        int expected = 0;

        int actual = solution.compareVersion(version1, version2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  version1 = "1.0", version2 = "1.0.0.0"
        // Output: 0
        String version1 = "1.0";
        String version2 = "1.0.0.0";
        int expected = 0;

        int actual = solution.compareVersion(version1, version2);

        assertEquals(expected, actual);
    }
}
