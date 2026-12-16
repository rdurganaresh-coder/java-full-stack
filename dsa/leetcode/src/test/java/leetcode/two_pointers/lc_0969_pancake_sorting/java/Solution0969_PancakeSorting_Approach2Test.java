package leetcode.two_pointers.lc_0969_pancake_sorting.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0969_PancakeSorting_Approach2}.
 * Problem: Pancake Sorting - https://leetcode.com/problems/pancake-sorting/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0969_PancakeSorting_Approach2Test {

    private final Solution0969_PancakeSorting_Approach2 solution = new Solution0969_PancakeSorting_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,2,4,1]
        // Output: [4,2,4,3]
        int[] arr = new int[]{3, 2, 4, 1};
        List<Integer> expected = List.of(4, 2, 4, 3);

        List<Integer> actual = solution.pancakeSort(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,2,3]
        // Output: []
        int[] arr = new int[]{1, 2, 3};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.pancakeSort(arr);

        assertEquals(expected, actual);
    }
}
