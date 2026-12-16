package leetcode.binary_search.lc_2234_maximum_total_beauty_of_the_gardens.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2234_MaximumTotalBeautyOfTheGardens}.
 * Problem: Maximum Total Beauty of the Gardens - https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2234_MaximumTotalBeautyOfTheGardensTest {

    private final Solution2234_MaximumTotalBeautyOfTheGardens solution = new Solution2234_MaximumTotalBeautyOfTheGardens();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  flowers = [1,3,1,1], newFlowers = 7, target = 6, full = 12, partial = 1
        // Output: 14
        int[] flowers = new int[]{1, 3, 1, 1};
        long newFlowers = 7L;
        int target = 6;
        int full = 12;
        int partial = 1;
        long expected = 14L;

        long actual = solution.maximumBeauty(flowers, newFlowers, target, full, partial);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  flowers = [2,4,5,3], newFlowers = 10, target = 5, full = 2, partial = 6
        // Output: 30
        int[] flowers = new int[]{2, 4, 5, 3};
        long newFlowers = 10L;
        int target = 5;
        int full = 2;
        int partial = 6;
        long expected = 30L;

        long actual = solution.maximumBeauty(flowers, newFlowers, target, full, partial);

        assertEquals(expected, actual);
    }
}
