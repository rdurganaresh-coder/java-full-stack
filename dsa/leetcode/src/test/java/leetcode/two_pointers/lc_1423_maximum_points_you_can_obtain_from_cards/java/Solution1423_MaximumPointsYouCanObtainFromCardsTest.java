package leetcode.two_pointers.lc_1423_maximum_points_you_can_obtain_from_cards.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1423_MaximumPointsYouCanObtainFromCards}.
 * Problem: Maximum Points You Can Obtain from Cards - https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1423_MaximumPointsYouCanObtainFromCardsTest {

    private final Solution1423_MaximumPointsYouCanObtainFromCards solution = new Solution1423_MaximumPointsYouCanObtainFromCards();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cardPoints = [1,2,3,4,5,6,1], k = 3
        // Output: 12
        int[] cardPoints = new int[]{1, 2, 3, 4, 5, 6, 1};
        int k = 3;
        int expected = 12;

        int actual = solution.maxScore(cardPoints, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cardPoints = [2,2,2], k = 2
        // Output: 4
        int[] cardPoints = new int[]{2, 2, 2};
        int k = 2;
        int expected = 4;

        int actual = solution.maxScore(cardPoints, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  cardPoints = [9,7,7,9,7,7,9], k = 7
        // Output: 55
        int[] cardPoints = new int[]{9, 7, 7, 9, 7, 7, 9};
        int k = 7;
        int expected = 55;

        int actual = solution.maxScore(cardPoints, k);

        assertEquals(expected, actual);
    }
}
