package leetcode.strings.lc_0771_jewels_and_stones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0771_JewelsAndStones}.
 * Problem: Jewels and Stones - https://leetcode.com/problems/jewels-and-stones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0771_JewelsAndStonesTest {

    private final Solution0771_JewelsAndStones solution = new Solution0771_JewelsAndStones();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  jewels = "aA", stones = "aAAbbbb"
        // Output: 3
        String jewels = "aA";
        String stones = "aAAbbbb";
        int expected = 3;

        int actual = solution.numJewelsInStones(jewels, stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  jewels = "z", stones = "ZZ"
        // Output: 0
        String jewels = "z";
        String stones = "ZZ";
        int expected = 0;

        int actual = solution.numJewelsInStones(jewels, stones);

        assertEquals(expected, actual);
    }
}
