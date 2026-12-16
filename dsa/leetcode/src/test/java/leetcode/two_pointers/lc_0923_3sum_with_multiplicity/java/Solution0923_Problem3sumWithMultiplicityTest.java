package leetcode.two_pointers.lc_0923_3sum_with_multiplicity.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0923_Problem3sumWithMultiplicity}.
 * Problem: 3Sum With Multiplicity - https://leetcode.com/problems/3sum-with-multiplicity/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0923_Problem3sumWithMultiplicityTest {

    private final Solution0923_Problem3sumWithMultiplicity solution = new Solution0923_Problem3sumWithMultiplicity();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,1,2,2,3,3,4,4,5,5], target = 8
        // Output: 20
        int[] arr = new int[]{1, 1, 2, 2, 3, 3, 4, 4, 5, 5};
        int target = 8;
        int expected = 20;

        int actual = solution.threeSumMulti(arr, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1,2,2,2,2], target = 5
        // Output: 12
        int[] arr = new int[]{1, 1, 2, 2, 2, 2};
        int target = 5;
        int expected = 12;

        int actual = solution.threeSumMulti(arr, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [2,1,3], target = 6
        // Output: 1
        int[] arr = new int[]{2, 1, 3};
        int target = 6;
        int expected = 1;

        int actual = solution.threeSumMulti(arr, target);

        assertEquals(expected, actual);
    }
}
