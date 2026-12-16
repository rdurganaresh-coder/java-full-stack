package leetcode.trees.lc_3479_fruits_into_baskets_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3479_FruitsIntoBasketsIii_Approach2}.
 * Problem: Fruits Into Baskets III - https://leetcode.com/problems/fruits-into-baskets-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3479_FruitsIntoBasketsIii_Approach2Test {

    private final Solution3479_FruitsIntoBasketsIii_Approach2 solution = new Solution3479_FruitsIntoBasketsIii_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  fruits = [4,2,5], baskets = [3,5,4]
        // Output: 1
        int[] fruits = new int[]{4, 2, 5};
        int[] baskets = new int[]{3, 5, 4};
        int expected = 1;

        int actual = solution.numOfUnplacedFruits(fruits, baskets);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  fruits = [3,6,1], baskets = [6,4,7]
        // Output: 0
        int[] fruits = new int[]{3, 6, 1};
        int[] baskets = new int[]{6, 4, 7};
        int expected = 0;

        int actual = solution.numOfUnplacedFruits(fruits, baskets);

        assertEquals(expected, actual);
    }
}
