package leetcode.binary_search.lc_1552_magnetic_force_between_two_balls.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1552_MagneticForceBetweenTwoBalls}.
 * Problem: Magnetic Force Between Two Balls - https://leetcode.com/problems/magnetic-force-between-two-balls/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1552_MagneticForceBetweenTwoBallsTest {

    private final Solution1552_MagneticForceBetweenTwoBalls solution = new Solution1552_MagneticForceBetweenTwoBalls();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  position = [1,2,3,4,7], m = 3
        // Output: 3
        int[] position = new int[]{1, 2, 3, 4, 7};
        int m = 3;
        int expected = 3;

        int actual = solution.maxDistance(position, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  position = [5,4,3,2,1,1000000000], m = 2
        // Output: 999999999
        int[] position = new int[]{5, 4, 3, 2, 1, 1000000000};
        int m = 2;
        int expected = 999999999;

        int actual = solution.maxDistance(position, m);

        assertEquals(expected, actual);
    }
}
