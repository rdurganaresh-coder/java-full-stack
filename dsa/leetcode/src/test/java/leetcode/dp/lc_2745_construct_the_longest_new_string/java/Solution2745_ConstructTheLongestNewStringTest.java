package leetcode.dp.lc_2745_construct_the_longest_new_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2745_ConstructTheLongestNewString}.
 * Problem: Construct the Longest New String - https://leetcode.com/problems/construct-the-longest-new-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2745_ConstructTheLongestNewStringTest {

    private final Solution2745_ConstructTheLongestNewString solution = new Solution2745_ConstructTheLongestNewString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 2, y = 5, z = 1
        // Output: 12
        int x = 2;
        int y = 5;
        int z = 1;
        int expected = 12;

        int actual = solution.longestString(x, y, z);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 3, y = 2, z = 2
        // Output: 14
        int x = 3;
        int y = 2;
        int z = 2;
        int expected = 14;

        int actual = solution.longestString(x, y, z);

        assertEquals(expected, actual);
    }
}
