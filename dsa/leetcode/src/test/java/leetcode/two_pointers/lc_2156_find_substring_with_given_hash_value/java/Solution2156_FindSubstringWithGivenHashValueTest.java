package leetcode.two_pointers.lc_2156_find_substring_with_given_hash_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2156_FindSubstringWithGivenHashValue}.
 * Problem: Find Substring With Given Hash Value - https://leetcode.com/problems/find-substring-with-given-hash-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2156_FindSubstringWithGivenHashValueTest {

    private final Solution2156_FindSubstringWithGivenHashValue solution = new Solution2156_FindSubstringWithGivenHashValue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcode", power = 7, modulo = 20, k = 2, hashValue = 0
        // Output: "ee"
        String s = "leetcode";
        int power = 7;
        int modulo = 20;
        int k = 2;
        int hashValue = 0;
        String expected = "ee";

        String actual = solution.subStrHash(s, power, modulo, k, hashValue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "fbxzaad", power = 31, modulo = 100, k = 3, hashValue = 32
        // Output: "fbx"
        String s = "fbxzaad";
        int power = 31;
        int modulo = 100;
        int k = 3;
        int hashValue = 32;
        String expected = "fbx";

        String actual = solution.subStrHash(s, power, modulo, k, hashValue);

        assertEquals(expected, actual);
    }
}
