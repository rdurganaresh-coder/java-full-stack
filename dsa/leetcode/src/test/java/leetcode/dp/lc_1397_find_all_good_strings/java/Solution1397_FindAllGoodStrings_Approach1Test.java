package leetcode.dp.lc_1397_find_all_good_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1397_FindAllGoodStrings_Approach1}.
 * Problem: Find All Good Strings - https://leetcode.com/problems/find-all-good-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1397_FindAllGoodStrings_Approach1Test {

    private final Solution1397_FindAllGoodStrings_Approach1 solution = new Solution1397_FindAllGoodStrings_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, s1 = "aa", s2 = "da", evil = "b"
        // Output: 51
        int n = 2;
        String s1 = "aa";
        String s2 = "da";
        String evil = "b";
        int expected = 51;

        int actual = solution.findGoodStrings(n, s1, s2, evil);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 8, s1 = "leetcode", s2 = "leetgoes", evil = "leet"
        // Output: 0
        int n = 8;
        String s1 = "leetcode";
        String s2 = "leetgoes";
        String evil = "leet";
        int expected = 0;

        int actual = solution.findGoodStrings(n, s1, s2, evil);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, s1 = "gx", s2 = "gz", evil = "x"
        // Output: 2
        int n = 2;
        String s1 = "gx";
        String s2 = "gz";
        String evil = "x";
        int expected = 2;

        int actual = solution.findGoodStrings(n, s1, s2, evil);

        assertEquals(expected, actual);
    }
}
