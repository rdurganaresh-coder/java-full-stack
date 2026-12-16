package leetcode.heaps.lc_1354_construct_target_array_with_multiple_sums.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1354_ConstructTargetArrayWithMultipleSums}.
 * Problem: Construct Target Array With Multiple Sums - https://leetcode.com/problems/construct-target-array-with-multiple-sums/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1354_ConstructTargetArrayWithMultipleSumsTest {

    private final Solution1354_ConstructTargetArrayWithMultipleSums solution = new Solution1354_ConstructTargetArrayWithMultipleSums();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = [9,3,5]
        // Output: true
        int[] target = new int[]{9, 3, 5};
        boolean expected = true;

        boolean actual = solution.isPossible(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = [1,1,1,2]
        // Output: false
        int[] target = new int[]{1, 1, 1, 2};
        boolean expected = false;

        boolean actual = solution.isPossible(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = [8,5]
        // Output: true
        int[] target = new int[]{8, 5};
        boolean expected = true;

        boolean actual = solution.isPossible(target);

        assertEquals(expected, actual);
    }
}
