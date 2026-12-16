package leetcode.math_bits.lc_0335_self_crossing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0335_SelfCrossing}.
 * Problem: Self Crossing - https://leetcode.com/problems/self-crossing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0335_SelfCrossingTest {

    private final Solution0335_SelfCrossing solution = new Solution0335_SelfCrossing();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  distance = [2,1,1,2]
        // Output: true
        int[] distance = new int[]{2, 1, 1, 2};
        boolean expected = true;

        boolean actual = solution.isSelfCrossing(distance);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  distance = [1,2,3,4]
        // Output: false
        int[] distance = new int[]{1, 2, 3, 4};
        boolean expected = false;

        boolean actual = solution.isSelfCrossing(distance);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  distance = [1,1,1,2,1]
        // Output: true
        int[] distance = new int[]{1, 1, 1, 2, 1};
        boolean expected = true;

        boolean actual = solution.isSelfCrossing(distance);

        assertEquals(expected, actual);
    }
}
