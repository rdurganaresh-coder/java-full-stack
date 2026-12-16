package leetcode.arrays.lc_0717_1_bit_and_2_bit_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0717_Problem1BitAnd2BitCharacters_Approach1}.
 * Problem: 1-bit and 2-bit Characters - https://leetcode.com/problems/1-bit-and-2-bit-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0717_Problem1BitAnd2BitCharacters_Approach1Test {

    private final Solution0717_Problem1BitAnd2BitCharacters_Approach1 solution = new Solution0717_Problem1BitAnd2BitCharacters_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bits = [1,0,0]
        // Output: true
        int[] bits = new int[]{1, 0, 0};
        boolean expected = true;

        boolean actual = solution.isOneBitCharacter(bits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bits = [1,1,1,0]
        // Output: false
        int[] bits = new int[]{1, 1, 1, 0};
        boolean expected = false;

        boolean actual = solution.isOneBitCharacter(bits);

        assertEquals(expected, actual);
    }
}
