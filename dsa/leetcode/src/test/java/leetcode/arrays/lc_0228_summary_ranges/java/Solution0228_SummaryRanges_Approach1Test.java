package leetcode.arrays.lc_0228_summary_ranges.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0228_SummaryRanges_Approach1}.
 * Problem: Summary Ranges - https://leetcode.com/problems/summary-ranges/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0228_SummaryRanges_Approach1Test {

    private final Solution0228_SummaryRanges_Approach1 solution = new Solution0228_SummaryRanges_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,2,4,5,7]
        // Output: ["0->2","4->5","7"]
        int[] nums = new int[]{0, 1, 2, 4, 5, 7};
        List<String> expected = List.of("0->2", "4->5", "7");

        List<String> actual = solution.summaryRanges(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,2,3,4,6,8,9]
        // Output: ["0","2->4","6","8->9"]
        int[] nums = new int[]{0, 2, 3, 4, 6, 8, 9};
        List<String> expected = List.of("0", "2->4", "6", "8->9");

        List<String> actual = solution.summaryRanges(nums);

        assertEquals(expected, actual);
    }
}
