package leetcode.arrays.lc_1298_maximum_candies_you_can_get_from_boxes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3}.
 * Problem: Maximum Candies You Can Get from Boxes - https://leetcode.com/problems/maximum-candies-you-can-get-from-boxes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3Test {

    private final Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3 solution = new Solution1298_MaximumCandiesYouCanGetFromBoxes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  status = [1,0,1,0], candies = [7,5,4,100], keys = [[],[],[1],[]], containedBoxes = [[1,2],[3],[],[]], initialBoxes = [0]
        // Output: 16
        int[] stat = new int[]{1, 0, 1, 0};
        int[] choco = new int[]{7, 5, 4, 100};
        List<List<Integer>> keys = new ArrayList<>(List.of(List.of(), List.of(), List.of(1), List.of()));
        List<List<Integer>> containedBoxes = new ArrayList<>(List.of(List.of(1, 2), List.of(3), List.of(), List.of()));
        int[] curBoxes = new int[]{0};
        int expected = 16;

        int actual = solution.maxCandies(stat, choco, keys, containedBoxes, curBoxes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  status = [1,0,0,0,0,0], candies = [1,1,1,1,1,1], keys = [[1,2,3,4,5],[],[],[],[],[]], containedBoxes = [[1,2,3,4,5],[],[],[],[],[]], initialBoxes = [0]
        // Output: 6
        int[] stat = new int[]{1, 0, 0, 0, 0, 0};
        int[] choco = new int[]{1, 1, 1, 1, 1, 1};
        List<List<Integer>> keys = new ArrayList<>(List.of(List.of(1, 2, 3, 4, 5), List.of(), List.of(), List.of(), List.of(), List.of()));
        List<List<Integer>> containedBoxes = new ArrayList<>(List.of(List.of(1, 2, 3, 4, 5), List.of(), List.of(), List.of(), List.of(), List.of()));
        int[] curBoxes = new int[]{0};
        int expected = 6;

        int actual = solution.maxCandies(stat, choco, keys, containedBoxes, curBoxes);

        assertEquals(expected, actual);
    }
}
