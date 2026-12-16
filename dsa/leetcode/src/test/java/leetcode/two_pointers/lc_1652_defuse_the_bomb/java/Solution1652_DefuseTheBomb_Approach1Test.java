package leetcode.two_pointers.lc_1652_defuse_the_bomb.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1652_DefuseTheBomb_Approach1}.
 * Problem: Defuse the Bomb - https://leetcode.com/problems/defuse-the-bomb/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1652_DefuseTheBomb_Approach1Test {

    private final Solution1652_DefuseTheBomb_Approach1 solution = new Solution1652_DefuseTheBomb_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  code = [5,7,1,4], k = 3
        // Output: [12,10,16,13]
        int[] code = new int[]{5, 7, 1, 4};
        int k = 3;
        int[] expected = new int[]{12, 10, 16, 13};

        int[] actual = solution.decrypt(code, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  code = [1,2,3,4], k = 0
        // Output: [0,0,0,0]
        int[] code = new int[]{1, 2, 3, 4};
        int k = 0;
        int[] expected = new int[]{0, 0, 0, 0};

        int[] actual = solution.decrypt(code, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  code = [2,4,9,3], k = -2
        // Output: [12,5,6,13]
        int[] code = new int[]{2, 4, 9, 3};
        int k = -2;
        int[] expected = new int[]{12, 5, 6, 13};

        int[] actual = solution.decrypt(code, k);

        assertArrayEquals(expected, actual);
    }
}
