package leetcode.stacks_queues.lc_1700_number_of_students_unable_to_eat_lunch.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1700_NumberOfStudentsUnableToEatLunch_Approach2}.
 * Problem: Number of Students Unable to Eat Lunch - https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1700_NumberOfStudentsUnableToEatLunch_Approach2Test {

    private final Solution1700_NumberOfStudentsUnableToEatLunch_Approach2 solution = new Solution1700_NumberOfStudentsUnableToEatLunch_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  students = [1,1,0,0], sandwiches = [0,1,0,1]
        // Output: 0
        int[] students = new int[]{1, 1, 0, 0};
        int[] sandwiches = new int[]{0, 1, 0, 1};
        int expected = 0;

        int actual = solution.countStudents(students, sandwiches);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  students = [1,1,1,0,0,1], sandwiches = [1,0,0,0,1,1]
        // Output: 3
        int[] students = new int[]{1, 1, 1, 0, 0, 1};
        int[] sandwiches = new int[]{1, 0, 0, 0, 1, 1};
        int expected = 3;

        int actual = solution.countStudents(students, sandwiches);

        assertEquals(expected, actual);
    }
}
