package leetcode.heaps.lc_0658_find_k_closest_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0658_FindKClosestElements}.
 * Problem: Find K Closest Elements - https://leetcode.com/problems/find-k-closest-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0658_FindKClosestElementsTest {

    private final Solution0658_FindKClosestElements solution = new Solution0658_FindKClosestElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,3,4,5], k = 4, x = 3
        // Output: [1,2,3,4]
        int[] arr = new int[]{1, 2, 3, 4, 5};
        int k = 4;
        int x = 3;
        List<Integer> expected = List.of(1, 2, 3, 4);

        List<Integer> actual = solution.findClosestElements(arr, k, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1,2,3,4,5], k = 4, x = -1
        // Output: [1,1,2,3]
        int[] arr = new int[]{1, 1, 2, 3, 4, 5};
        int k = 4;
        int x = -1;
        List<Integer> expected = List.of(1, 1, 2, 3);

        List<Integer> actual = solution.findClosestElements(arr, k, x);

        assertEquals(expected, actual);
    }
}
