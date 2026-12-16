package leetcode.arrays.lc_0798_smallest_rotation_with_highest_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0798_SmallestRotationWithHighestScore}.
 * Problem: Smallest Rotation with Highest Score - https://leetcode.com/problems/smallest-rotation-with-highest-score/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0798_SmallestRotationWithHighestScoreTest {

    private final Solution0798_SmallestRotationWithHighestScore solution = new Solution0798_SmallestRotationWithHighestScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,1,4,0]
        // Output: 3
        int[] nums = new int[]{2, 3, 1, 4, 0};
        int expected = 3;

        int actual = solution.bestRotation(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,0,2,4]
        // Output: 0
        int[] nums = new int[]{1, 3, 0, 2, 4};
        int expected = 0;

        int actual = solution.bestRotation(nums);

        assertEquals(expected, actual);
    }
}
