package leetcode.dp.lc_2086_minimum_number_of_food_buckets_to_feed_the_hamsters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2}.
 * Problem: Minimum Number of Food Buckets to Feed the Hamsters - https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2Test {

    private final Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2 solution = new Solution2086_MinimumNumberOfFoodBucketsToFeedTheHamsters_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  hamsters = "H..H"
        // Output: 2
        String hamsters = "H..H";
        int expected = 2;

        int actual = solution.minimumBuckets(hamsters);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  hamsters = ".H.H."
        // Output: 1
        String hamsters = ".H.H.";
        int expected = 1;

        int actual = solution.minimumBuckets(hamsters);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  hamsters = ".HHH."
        // Output: -1
        String hamsters = ".HHH.";
        int expected = -1;

        int actual = solution.minimumBuckets(hamsters);

        assertEquals(expected, actual);
    }
}
