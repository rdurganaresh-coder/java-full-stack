package leetcode.math_bits.lc_1103_distribute_candies_to_people.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1103_DistributeCandiesToPeople}.
 * Problem: Distribute Candies to People - https://leetcode.com/problems/distribute-candies-to-people/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1103_DistributeCandiesToPeopleTest {

    private final Solution1103_DistributeCandiesToPeople solution = new Solution1103_DistributeCandiesToPeople();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  candies = 7, num_people = 4
        // Output: [1,2,3,1]
        int candies = 7;
        int num_people = 4;
        int[] expected = new int[]{1, 2, 3, 1};

        int[] actual = solution.distributeCandies(candies, num_people);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  candies = 10, num_people = 3
        // Output: [5,2,3]
        int candies = 10;
        int num_people = 3;
        int[] expected = new int[]{5, 2, 3};

        int[] actual = solution.distributeCandies(candies, num_people);

        assertArrayEquals(expected, actual);
    }
}
