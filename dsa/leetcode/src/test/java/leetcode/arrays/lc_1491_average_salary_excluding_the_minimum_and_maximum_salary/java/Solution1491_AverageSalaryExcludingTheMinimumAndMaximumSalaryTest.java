package leetcode.arrays.lc_1491_average_salary_excluding_the_minimum_and_maximum_salary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalary}.
 * Problem: Average Salary Excluding the Minimum and Maximum Salary - https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalaryTest {

    private final Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalary solution = new Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalary();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  salary = [4000,3000,1000,2000]
        // Output: 2500.00000
        int[] salary = new int[]{4000, 3000, 1000, 2000};
        double expected = 2500.0;

        double actual = solution.average(salary);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  salary = [1000,2000,3000]
        // Output: 2000.00000
        int[] salary = new int[]{1000, 2000, 3000};
        double expected = 2000.0;

        double actual = solution.average(salary);

        assertEquals(expected, actual, 1e-5);
    }
}
