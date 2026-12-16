package leetcode.heaps.lc_1338_reduce_array_size_to_the_half.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1338_ReduceArraySizeToTheHalf}.
 * Problem: Reduce Array Size to The Half - https://leetcode.com/problems/reduce-array-size-to-the-half/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1338_ReduceArraySizeToTheHalfTest {

    private final Solution1338_ReduceArraySizeToTheHalf solution = new Solution1338_ReduceArraySizeToTheHalf();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,3,3,3,5,5,5,2,2,7]
        // Output: 2
        int[] arr = new int[]{3, 3, 3, 3, 5, 5, 5, 2, 2, 7};
        int expected = 2;

        int actual = solution.minSetSize(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [7,7,7,7,7,7]
        // Output: 1
        int[] arr = new int[]{7, 7, 7, 7, 7, 7};
        int expected = 1;

        int actual = solution.minSetSize(arr);

        assertEquals(expected, actual);
    }
}
