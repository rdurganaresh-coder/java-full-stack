package leetcode.binary_search.lc_1894_find_the_student_that_will_replace_the_chalk.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2}.
 * Problem: Find the Student that Will Replace the Chalk - https://leetcode.com/problems/find-the-student-that-will-replace-the-chalk/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2Test {

    private final Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2 solution = new Solution1894_FindTheStudentThatWillReplaceTheChalk_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  chalk = [5,1,5], k = 22
        // Output: 0
        int[] chalk = new int[]{5, 1, 5};
        int k = 22;
        int expected = 0;

        int actual = solution.chalkReplacer(chalk, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  chalk = [3,4,1,2], k = 25
        // Output: 1
        int[] chalk = new int[]{3, 4, 1, 2};
        int k = 25;
        int expected = 1;

        int actual = solution.chalkReplacer(chalk, k);

        assertEquals(expected, actual);
    }
}
