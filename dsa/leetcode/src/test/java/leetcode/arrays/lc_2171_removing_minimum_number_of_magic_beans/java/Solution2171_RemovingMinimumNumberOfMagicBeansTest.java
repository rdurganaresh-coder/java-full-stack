package leetcode.arrays.lc_2171_removing_minimum_number_of_magic_beans.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2171_RemovingMinimumNumberOfMagicBeans}.
 * Problem: Removing Minimum Number of Magic Beans - https://leetcode.com/problems/removing-minimum-number-of-magic-beans/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2171_RemovingMinimumNumberOfMagicBeansTest {

    private final Solution2171_RemovingMinimumNumberOfMagicBeans solution = new Solution2171_RemovingMinimumNumberOfMagicBeans();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  beans = [4,1,6,5]
        // Output: 4
        int[] beans = new int[]{4, 1, 6, 5};
        long expected = 4L;

        long actual = solution.minimumRemoval(beans);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  beans = [2,10,3,2]
        // Output: 7
        int[] beans = new int[]{2, 10, 3, 2};
        long expected = 7L;

        long actual = solution.minimumRemoval(beans);

        assertEquals(expected, actual);
    }
}
