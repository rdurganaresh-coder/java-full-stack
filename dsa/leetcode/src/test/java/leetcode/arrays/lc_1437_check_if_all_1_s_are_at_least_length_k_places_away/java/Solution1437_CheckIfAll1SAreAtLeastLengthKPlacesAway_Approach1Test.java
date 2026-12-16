package leetcode.arrays.lc_1437_check_if_all_1_s_are_at_least_length_k_places_away.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1}.
 * Problem: Check If All 1's Are at Least Length K Places Away - https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1Test {

    private final Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1 solution = new Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,0,0,1,0,0,1], k = 2
        // Output: true
        int[] nums = new int[]{1, 0, 0, 0, 1, 0, 0, 1};
        int k = 2;
        boolean expected = true;

        boolean actual = solution.kLengthApart(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,0,0,1,0,1], k = 2
        // Output: false
        int[] nums = new int[]{1, 0, 0, 1, 0, 1};
        int k = 2;
        boolean expected = false;

        boolean actual = solution.kLengthApart(nums, k);

        assertEquals(expected, actual);
    }
}
