package leetcode.binary_search.lc_1346_check_if_n_and_its_double_exist.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1346_CheckIfNAndItsDoubleExist_Approach1}.
 * Problem: Check If N and Its Double Exist - https://leetcode.com/problems/check-if-n-and-its-double-exist/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1346_CheckIfNAndItsDoubleExist_Approach1Test {

    private final Solution1346_CheckIfNAndItsDoubleExist_Approach1 solution = new Solution1346_CheckIfNAndItsDoubleExist_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [10,2,5,3]
        // Output: true
        int[] arr = new int[]{10, 2, 5, 3};
        boolean expected = true;

        boolean actual = solution.checkIfExist(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [3,1,7,11]
        // Output: false
        int[] arr = new int[]{3, 1, 7, 11};
        boolean expected = false;

        boolean actual = solution.checkIfExist(arr);

        assertEquals(expected, actual);
    }
}
