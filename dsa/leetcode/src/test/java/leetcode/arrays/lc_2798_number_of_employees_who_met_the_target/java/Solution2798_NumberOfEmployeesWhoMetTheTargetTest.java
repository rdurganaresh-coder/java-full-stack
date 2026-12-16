package leetcode.arrays.lc_2798_number_of_employees_who_met_the_target.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2798_NumberOfEmployeesWhoMetTheTarget}.
 * Problem: Number of Employees Who Met the Target - https://leetcode.com/problems/number-of-employees-who-met-the-target/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2798_NumberOfEmployeesWhoMetTheTargetTest {

    private final Solution2798_NumberOfEmployeesWhoMetTheTarget solution = new Solution2798_NumberOfEmployeesWhoMetTheTarget();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  hours = [0,1,2,3,4], target = 2
        // Output: 3
        int[] hours = new int[]{0, 1, 2, 3, 4};
        int target = 2;
        int expected = 3;

        int actual = solution.numberOfEmployeesWhoMetTarget(hours, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  hours = [5,1,4,2,2], target = 6
        // Output: 0
        int[] hours = new int[]{5, 1, 4, 2, 2};
        int target = 6;
        int expected = 0;

        int actual = solution.numberOfEmployeesWhoMetTarget(hours, target);

        assertEquals(expected, actual);
    }
}
