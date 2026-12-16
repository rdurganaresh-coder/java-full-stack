package leetcode.strings.lc_1897_redistribute_characters_to_make_all_strings_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1}.
 * Problem: Redistribute Characters to Make All Strings Equal - https://leetcode.com/problems/redistribute-characters-to-make-all-strings-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1Test {

    private final Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1 solution = new Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abc","aabc","bc"]
        // Output: true
        String[] words = new String[]{"abc", "aabc", "bc"};
        boolean expected = true;

        boolean actual = solution.makeEqual(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["ab","a"]
        // Output: false
        String[] words = new String[]{"ab", "a"};
        boolean expected = false;

        boolean actual = solution.makeEqual(words);

        assertEquals(expected, actual);
    }
}
