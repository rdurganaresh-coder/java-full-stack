package leetcode.arrays.lc_1921_eliminate_maximum_number_of_monsters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1921_EliminateMaximumNumberOfMonsters_Approach1}.
 * Problem: Eliminate Maximum Number of Monsters - https://leetcode.com/problems/eliminate-maximum-number-of-monsters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1921_EliminateMaximumNumberOfMonsters_Approach1Test {

    private final Solution1921_EliminateMaximumNumberOfMonsters_Approach1 solution = new Solution1921_EliminateMaximumNumberOfMonsters_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dist = [1,3,4], speed = [1,1,1]
        // Output: 3
        int[] dist = new int[]{1, 3, 4};
        int[] speed = new int[]{1, 1, 1};
        int expected = 3;

        int actual = solution.eliminateMaximum(dist, speed);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dist = [1,1,2,3], speed = [1,1,1,1]
        // Output: 1
        int[] dist = new int[]{1, 1, 2, 3};
        int[] speed = new int[]{1, 1, 1, 1};
        int expected = 1;

        int actual = solution.eliminateMaximum(dist, speed);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  dist = [3,2,4], speed = [5,3,2]
        // Output: 1
        int[] dist = new int[]{3, 2, 4};
        int[] speed = new int[]{5, 3, 2};
        int expected = 1;

        int actual = solution.eliminateMaximum(dist, speed);

        assertEquals(expected, actual);
    }
}
