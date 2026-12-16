package leetcode.binary_search.lc_3006_find_beautiful_indices_in_the_given_array_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3006_FindBeautifulIndicesInTheGivenArrayI}.
 * Problem: Find Beautiful Indices in the Given Array I - https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3006_FindBeautifulIndicesInTheGivenArrayITest {

    private final Solution3006_FindBeautifulIndicesInTheGivenArrayI solution = new Solution3006_FindBeautifulIndicesInTheGivenArrayI();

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
