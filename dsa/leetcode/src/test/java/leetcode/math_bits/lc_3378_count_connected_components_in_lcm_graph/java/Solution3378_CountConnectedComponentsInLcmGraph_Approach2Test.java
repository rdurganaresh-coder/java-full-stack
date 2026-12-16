package leetcode.math_bits.lc_3378_count_connected_components_in_lcm_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3378_CountConnectedComponentsInLcmGraph_Approach2}.
 * Problem: Count Connected Components in LCM Graph - https://leetcode.com/problems/count-connected-components-in-lcm-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3378_CountConnectedComponentsInLcmGraph_Approach2Test {

    private final Solution3378_CountConnectedComponentsInLcmGraph_Approach2 solution = new Solution3378_CountConnectedComponentsInLcmGraph_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,8,3,9], threshold = 5
        // Output: 4
        int[] nums = new int[]{2, 4, 8, 3, 9};
        int th = 5;
        int expected = 4;

        int actual = solution.countComponents(nums, th);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,8,3,9,12], threshold = 10
        // Output: 2
        int[] nums = new int[]{2, 4, 8, 3, 9, 12};
        int th = 10;
        int expected = 2;

        int actual = solution.countComponents(nums, th);

        assertEquals(expected, actual);
    }
}
