package leetcode.binary_search.lc_1739_building_boxes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1739_BuildingBoxes_Approach1}.
 * Problem: Building Boxes - https://leetcode.com/problems/building-boxes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1739_BuildingBoxes_Approach1Test {

    private final Solution1739_BuildingBoxes_Approach1 solution = new Solution1739_BuildingBoxes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 3
        int n = 3;
        int expected = 3;

        int actual = solution.minimumBoxes(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4
        // Output: 3
        int n = 4;
        int expected = 3;

        int actual = solution.minimumBoxes(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 10
        // Output: 6
        int n = 10;
        int expected = 6;

        int actual = solution.minimumBoxes(n);

        assertEquals(expected, actual);
    }
}
