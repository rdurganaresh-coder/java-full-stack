package leetcode.arrays.lc_2899_last_visited_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2899_LastVisitedIntegers_Approach1}.
 * Problem: Last Visited Integers - https://leetcode.com/problems/last-visited-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2899_LastVisitedIntegers_Approach1Test {

    private final Solution2899_LastVisitedIntegers_Approach1 solution = new Solution2899_LastVisitedIntegers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,-1,-1,-1]
        // Output: [2,1,-1]
        int[] nums = new int[]{1, 2, -1, -1, -1};
        List<Integer> expected = List.of(2, 1, -1);

        List<Integer> actual = solution.lastVisitedIntegers(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,-1,2,-1,-1]
        // Output: [1,2,1]
        int[] nums = new int[]{1, -1, 2, -1, -1};
        List<Integer> expected = List.of(1, 2, 1);

        List<Integer> actual = solution.lastVisitedIntegers(nums);

        assertEquals(expected, actual);
    }
}
