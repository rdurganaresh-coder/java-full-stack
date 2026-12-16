package leetcode.math_bits.lc_0461_hamming_distance.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0461_HammingDistance}.
 * Problem: Hamming Distance - https://leetcode.com/problems/hamming-distance/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0461_HammingDistanceTest {

    private final Solution0461_HammingDistance solution = new Solution0461_HammingDistance();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 1, y = 4
        // Output: 2
        int x = 1;
        int y = 4;
        int expected = 2;

        int actual = solution.hammingDistance(x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 3, y = 1
        // Output: 1
        int x = 3;
        int y = 1;
        int expected = 1;

        int actual = solution.hammingDistance(x, y);

        assertEquals(expected, actual);
    }
}
