package leetcode.two_pointers.lc_0220_contains_duplicate_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0220_ContainsDuplicateIii}.
 * Problem: Contains Duplicate III - https://leetcode.com/problems/contains-duplicate-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0220_ContainsDuplicateIiiTest {

    private final Solution0220_ContainsDuplicateIii solution = new Solution0220_ContainsDuplicateIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,1], indexDiff = 3, valueDiff = 0
        // Output: true
        int[] nums = new int[]{1, 2, 3, 1};
        int indexDiff = 3;
        int valueDiff = 0;
        boolean expected = true;

        boolean actual = solution.containsNearbyAlmostDuplicate(nums, indexDiff, valueDiff);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5,9,1,5,9], indexDiff = 2, valueDiff = 3
        // Output: false
        int[] nums = new int[]{1, 5, 9, 1, 5, 9};
        int indexDiff = 2;
        int valueDiff = 3;
        boolean expected = false;

        boolean actual = solution.containsNearbyAlmostDuplicate(nums, indexDiff, valueDiff);

        assertEquals(expected, actual);
    }
}
