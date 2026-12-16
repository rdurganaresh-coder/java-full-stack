package leetcode.arrays.lc_1431_kids_with_the_greatest_number_of_candies.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2}.
 * Problem: Kids With the Greatest Number of Candies - https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2Test {

    private final Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2 solution = new Solution1431_KidsWithTheGreatestNumberOfCandies_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  candies = [2,3,5,1,3], extraCandies = 3
        // Output: [true,true,true,false,true]
        int[] candies = new int[]{2, 3, 5, 1, 3};
        int extraCandies = 3;
        List<Boolean> expected = List.of(true, true, true, false, true);

        List<Boolean> actual = solution.kidsWithCandies(candies, extraCandies);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  candies = [4,2,1,1,2], extraCandies = 1
        // Output: [true,false,false,false,false]
        int[] candies = new int[]{4, 2, 1, 1, 2};
        int extraCandies = 1;
        List<Boolean> expected = List.of(true, false, false, false, false);

        List<Boolean> actual = solution.kidsWithCandies(candies, extraCandies);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  candies = [12,1,12], extraCandies = 10
        // Output: [true,false,true]
        int[] candies = new int[]{12, 1, 12};
        int extraCandies = 10;
        List<Boolean> expected = List.of(true, false, true);

        List<Boolean> actual = solution.kidsWithCandies(candies, extraCandies);

        assertEquals(expected, actual);
    }
}
