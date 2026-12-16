package leetcode.arrays.lc_1299_replace_elements_with_greatest_element_on_right_side.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1299_ReplaceElementsWithGreatestElementOnRightSide}.
 * Problem: Replace Elements with Greatest Element on Right Side - https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1299_ReplaceElementsWithGreatestElementOnRightSideTest {

    private final Solution1299_ReplaceElementsWithGreatestElementOnRightSide solution = new Solution1299_ReplaceElementsWithGreatestElementOnRightSide();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [17,18,5,4,6,1]
        // Output: [18,6,6,6,1,-1]
        int[] arr = new int[]{17, 18, 5, 4, 6, 1};
        int[] expected = new int[]{18, 6, 6, 6, 1, -1};

        int[] actual = solution.replaceElements(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [400]
        // Output: [-1]
        int[] arr = new int[]{400};
        int[] expected = new int[]{-1};

        int[] actual = solution.replaceElements(arr);

        assertArrayEquals(expected, actual);
    }
}
