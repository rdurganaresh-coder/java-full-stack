package leetcode.two_pointers.lc_2269_find_the_k_beauty_of_a_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2269_FindTheKBeautyOfANumber_Approach1}.
 * Problem: Find the K-Beauty of a Number - https://leetcode.com/problems/find-the-k-beauty-of-a-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2269_FindTheKBeautyOfANumber_Approach1Test {

    private final Solution2269_FindTheKBeautyOfANumber_Approach1 solution = new Solution2269_FindTheKBeautyOfANumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 240, k = 2
        // Output: 2
        int num = 240;
        int k = 2;
        int expected = 2;

        int actual = solution.divisorSubstrings(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 430043, k = 2
        // Output: 2
        int num = 430043;
        int k = 2;
        int expected = 2;

        int actual = solution.divisorSubstrings(num, k);

        assertEquals(expected, actual);
    }
}
