package leetcode.heaps.lc_3572_maximize_y_sum_by_picking_a_triplet_of_distinct_x_values.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2}.
 * Problem: Maximize YSum by Picking a Triplet of Distinct XValues - https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2Test {

    private final Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2 solution = new Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = [1,2,1,3,2], y = [5,3,4,6,2]
        // Output: 14
        int[] x = new int[]{1, 2, 1, 3, 2};
        int[] y = new int[]{5, 3, 4, 6, 2};
        int expected = 14;

        int actual = solution.maxSumDistinctTriplet(x, y);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = [1,2,1,2], y = [4,5,6,7]
        // Output: -1
        int[] x = new int[]{1, 2, 1, 2};
        int[] y = new int[]{4, 5, 6, 7};
        int expected = -1;

        int actual = solution.maxSumDistinctTriplet(x, y);

        assertEquals(expected, actual);
    }
}
