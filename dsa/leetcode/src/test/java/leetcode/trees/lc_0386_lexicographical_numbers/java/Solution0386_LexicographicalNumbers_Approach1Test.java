package leetcode.trees.lc_0386_lexicographical_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0386_LexicographicalNumbers_Approach1}.
 * Problem: Lexicographical Numbers - https://leetcode.com/problems/lexicographical-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0386_LexicographicalNumbers_Approach1Test {

    private final Solution0386_LexicographicalNumbers_Approach1 solution = new Solution0386_LexicographicalNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 13
        // Output: [1,10,11,12,13,2,3,4,5,6,7,8,9]
        int n = 13;
        List<Integer> expected = List.of(1, 10, 11, 12, 13, 2, 3, 4, 5, 6, 7, 8, 9);

        List<Integer> actual = solution.lexicalOrder(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: [1,2]
        int n = 2;
        List<Integer> expected = List.of(1, 2);

        List<Integer> actual = solution.lexicalOrder(n);

        assertEquals(expected, actual);
    }
}
