package leetcode.dp.lc_0458_poor_pigs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0458_PoorPigs}.
 * Problem: Poor Pigs - https://leetcode.com/problems/poor-pigs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0458_PoorPigsTest {

    private final Solution0458_PoorPigs solution = new Solution0458_PoorPigs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  buckets = 4, minutesToDie = 15, minutesToTest = 15
        // Output: 2
        int buckets = 4;
        int minutesToDie = 15;
        int minutesToTest = 15;
        int expected = 2;

        int actual = solution.poorPigs(buckets, minutesToDie, minutesToTest);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  buckets = 4, minutesToDie = 15, minutesToTest = 30
        // Output: 2
        int buckets = 4;
        int minutesToDie = 15;
        int minutesToTest = 30;
        int expected = 2;

        int actual = solution.poorPigs(buckets, minutesToDie, minutesToTest);

        assertEquals(expected, actual);
    }
}
