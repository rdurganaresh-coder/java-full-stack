package leetcode.binary_search.lc_3008_find_beautiful_indices_in_the_given_array_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1}.
 * Problem: Find Beautiful Indices in the Given Array II - https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1Test {

    private final Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1 solution = new Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "isawsquirrelnearmysquirrelhouseohmy", a = "my", b = "squirrel", k = 15
        // Output: [16,33]
        String s = "isawsquirrelnearmysquirrelhouseohmy";
        String a = "my";
        String b = "squirrel";
        int k = 15;
        List<Integer> expected = List.of(16, 33);

        List<Integer> actual = solution.beautifulIndices(s, a, b, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd", a = "a", b = "a", k = 4
        // Output: [0]
        String s = "abcd";
        String a = "a";
        String b = "a";
        int k = 4;
        List<Integer> expected = List.of(0);

        List<Integer> actual = solution.beautifulIndices(s, a, b, k);

        assertEquals(expected, actual);
    }
}
