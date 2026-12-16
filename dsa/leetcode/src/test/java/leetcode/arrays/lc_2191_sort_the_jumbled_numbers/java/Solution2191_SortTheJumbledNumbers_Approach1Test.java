package leetcode.arrays.lc_2191_sort_the_jumbled_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2191_SortTheJumbledNumbers_Approach1}.
 * Problem: Sort the Jumbled Numbers - https://leetcode.com/problems/sort-the-jumbled-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2191_SortTheJumbledNumbers_Approach1Test {

    private final Solution2191_SortTheJumbledNumbers_Approach1 solution = new Solution2191_SortTheJumbledNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mapping = [8,9,4,0,2,1,3,5,7,6], nums = [991,338,38]
        // Output: [338,38,991]
        int[] mapping = new int[]{8, 9, 4, 0, 2, 1, 3, 5, 7, 6};
        int[] nums = new int[]{991, 338, 38};
        int[] expected = new int[]{338, 38, 991};

        int[] actual = solution.sortJumbled(mapping, nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mapping = [0,1,2,3,4,5,6,7,8,9], nums = [789,456,123]
        // Output: [123,456,789]
        int[] mapping = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[] nums = new int[]{789, 456, 123};
        int[] expected = new int[]{123, 456, 789};

        int[] actual = solution.sortJumbled(mapping, nums);

        assertArrayEquals(expected, actual);
    }
}
