package leetcode.arrays.lc_1282_group_the_people_given_the_group_size_they_belong_to.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongTo}.
 * Problem: Group the People Given the Group Size They Belong To - https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongToTest {

    private final Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongTo solution = new Solution1282_GroupThePeopleGivenTheGroupSizeTheyBelongTo();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  groupSizes = [3,3,3,3,3,1,3]
        // Output: [[5],[0,1,2],[3,4,6]]
        int[] groupSizes = new int[]{3, 3, 3, 3, 3, 1, 3};
        List<List<Integer>> expected = List.of(List.of(5), List.of(0, 1, 2), List.of(3, 4, 6));

        List<List<Integer>> actual = solution.groupThePeople(groupSizes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  groupSizes = [2,1,3,3,3,2]
        // Output: [[1],[0,5],[2,3,4]]
        int[] groupSizes = new int[]{2, 1, 3, 3, 3, 2};
        List<List<Integer>> expected = List.of(List.of(1), List.of(0, 5), List.of(2, 3, 4));

        List<List<Integer>> actual = solution.groupThePeople(groupSizes);

        assertEquals(expected, actual);
    }
}
