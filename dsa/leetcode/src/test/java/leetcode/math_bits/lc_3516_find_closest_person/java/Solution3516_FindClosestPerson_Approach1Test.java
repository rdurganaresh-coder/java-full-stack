package leetcode.math_bits.lc_3516_find_closest_person.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3516_FindClosestPerson_Approach1}.
 * Problem: Find Closest Person - https://leetcode.com/problems/find-closest-person/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3516_FindClosestPerson_Approach1Test {

    private final Solution3516_FindClosestPerson_Approach1 solution = new Solution3516_FindClosestPerson_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 2, y = 7, z = 4
        // Output: 1
        int x = 2;
        int y = 7;
        int z = 4;
        int expected = 1;

        int actual = solution.findClosest(x, y, z);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 2, y = 5, z = 6
        // Output: 2
        int x = 2;
        int y = 5;
        int z = 6;
        int expected = 2;

        int actual = solution.findClosest(x, y, z);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  x = 1, y = 5, z = 3
        // Output: 0
        int x = 1;
        int y = 5;
        int z = 3;
        int expected = 0;

        int actual = solution.findClosest(x, y, z);

        assertEquals(expected, actual);
    }
}
