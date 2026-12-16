package leetcode.arrays.lc_1619_mean_of_array_after_removing_some_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1619_MeanOfArrayAfterRemovingSomeElements}.
 * Problem: Mean of Array After Removing Some Elements - https://leetcode.com/problems/mean-of-array-after-removing-some-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1619_MeanOfArrayAfterRemovingSomeElementsTest {

    private final Solution1619_MeanOfArrayAfterRemovingSomeElements solution = new Solution1619_MeanOfArrayAfterRemovingSomeElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,3]
        // Output: 2.00000
        int[] arr = new int[]{1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3};
        double expected = 2.0;

        double actual = solution.trimMean(arr);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [6,2,7,5,1,2,0,3,10,2,5,0,5,5,0,8,7,6,8,0]
        // Output: 4.00000
        int[] arr = new int[]{6, 2, 7, 5, 1, 2, 0, 3, 10, 2, 5, 0, 5, 5, 0, 8, 7, 6, 8, 0};
        double expected = 4.0;

        double actual = solution.trimMean(arr);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [6,0,7,0,7,5,7,8,3,4,0,7,8,1,6,8,1,1,2,4,8,1,9,5,4,3,8,5,10,8,6,6,1,0,6,10,8,2,3,4]
        // Output: 4.77778
        int[] arr = new int[]{6, 0, 7, 0, 7, 5, 7, 8, 3, 4, 0, 7, 8, 1, 6, 8, 1, 1, 2, 4, 8, 1, 9, 5, 4, 3, 8, 5, 10, 8, 6, 6, 1, 0, 6, 10, 8, 2, 3, 4};
        double expected = 4.77778;

        double actual = solution.trimMean(arr);

        assertEquals(expected, actual, 1e-5);
    }
}
