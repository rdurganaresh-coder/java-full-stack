package leetcode.arrays.lc_2860_happy_students.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2860_HappyStudents}.
 * Problem: Happy Students - https://leetcode.com/problems/happy-students/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2860_HappyStudentsTest {

    private final Solution2860_HappyStudents solution = new Solution2860_HappyStudents();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1]
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(1, 1));
        int expected = 2;

        int actual = solution.countWays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,0,3,3,6,7,2,7]
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(6, 0, 3, 3, 6, 7, 2, 7));
        int expected = 3;

        int actual = solution.countWays(nums);

        assertEquals(expected, actual);
    }
}
