package leetcode.arrays.lc_1298_maximum_candies_you_can_get_from_boxes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1}.
 * Problem: Maximum Candies You Can Get from Boxes - https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1Test {

    private final Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1 solution = new Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  status = [1,0,1,0], candies = [7,5,4,100], keys = [[],[],[1],[]], containedBoxes = [[1,2],[3],[],[]], initialBoxes = [0]
        // Output: 16
        int[] status = new int[]{1, 0, 1, 0};
        int[] candies = new int[]{7, 5, 4, 100};
        int[][] keys = new int[][]{{}, {}, {1}, {}};
        int[][] containedBoxes = new int[][]{{1, 2}, {3}, {}, {}};
        int[] initialBoxes = new int[]{0};
        int expected = 16;

        int actual = solution.maxCandies(status, candies, keys, containedBoxes, initialBoxes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  status = [1,0,0,0,0,0], candies = [1,1,1,1,1,1], keys = [[1,2,3,4,5],[],[],[],[],[]], containedBoxes = [[1,2,3,4,5],[],[],[],[],[]], initialBoxes = [0]
        // Output: 6
        int[] status = new int[]{1, 0, 0, 0, 0, 0};
        int[] candies = new int[]{1, 1, 1, 1, 1, 1};
        int[][] keys = new int[][]{{1, 2, 3, 4, 5}, {}, {}, {}, {}, {}};
        int[][] containedBoxes = new int[][]{{1, 2, 3, 4, 5}, {}, {}, {}, {}, {}};
        int[] initialBoxes = new int[]{0};
        int expected = 6;

        int actual = solution.maxCandies(status, candies, keys, containedBoxes, initialBoxes);

        assertEquals(expected, actual);
    }
}
