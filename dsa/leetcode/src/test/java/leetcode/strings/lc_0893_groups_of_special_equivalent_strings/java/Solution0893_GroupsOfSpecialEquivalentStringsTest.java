package leetcode.strings.lc_0893_groups_of_special_equivalent_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0893_GroupsOfSpecialEquivalentStrings}.
 * Problem: Groups of Special-Equivalent Strings - https://leetcode.com/problems/groups-of-special-equivalent-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0893_GroupsOfSpecialEquivalentStringsTest {

    private final Solution0893_GroupsOfSpecialEquivalentStrings solution = new Solution0893_GroupsOfSpecialEquivalentStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abcd","cdab","cbad","xyzz","zzxy","zzyx"]
        // Output: 3
        String[] words = new String[]{"abcd", "cdab", "cbad", "xyzz", "zzxy", "zzyx"};
        int expected = 3;

        int actual = solution.numSpecialEquivGroups(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["abc","acb","bac","bca","cab","cba"]
        // Output: 3
        String[] words = new String[]{"abc", "acb", "bac", "bca", "cab", "cba"};
        int expected = 3;

        int actual = solution.numSpecialEquivGroups(words);

        assertEquals(expected, actual);
    }
}
