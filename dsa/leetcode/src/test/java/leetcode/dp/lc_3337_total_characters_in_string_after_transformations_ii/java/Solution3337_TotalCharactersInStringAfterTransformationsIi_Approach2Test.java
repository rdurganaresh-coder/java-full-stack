package leetcode.dp.lc_3337_total_characters_in_string_after_transformations_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2}.
 * Problem: Total Characters in String After Transformations II - https://leetcode.com/problems/total-characters-in-string-after-transformations-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2Test {

    private final Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2 solution = new Solution3337_TotalCharactersInStringAfterTransformationsIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcyy", t = 2, nums = [1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,2]
        // Output: 7
        String s = "abcyy";
        int t = 2;
        List<Integer> nums = new ArrayList<>(List.of(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2));
        int expected = 7;

        int actual = solution.lengthAfterTransformations(s, t, nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "azbk", t = 1, nums = [2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2]
        // Output: 8
        String s = "azbk";
        int t = 1;
        List<Integer> nums = new ArrayList<>(List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2));
        int expected = 8;

        int actual = solution.lengthAfterTransformations(s, t, nums);

        assertEquals(expected, actual);
    }
}
