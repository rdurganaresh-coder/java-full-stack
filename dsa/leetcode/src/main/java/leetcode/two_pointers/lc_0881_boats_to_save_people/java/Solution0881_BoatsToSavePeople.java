package leetcode.two_pointers.lc_0881_boats_to_save_people.java;

// Problem: Boats to Save People
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/boats-to-save-people/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #881 - Boats to Save People (Medium)
 *
 * You are given an array people where people[i] is the weight of the i^th person, and an infinite number of
 * boats where each boat can carry a maximum weight of limit. Each boat carries at most two people at the
 * same time, provided the sum of the weight of those people is at most limit.
 *
 * Return the minimum number of boats to carry every given person.
 *
 * Example 1:
 *
 * Input: people = [1,2], limit = 3
 * Output: 1
 * Explanation: 1 boat (1, 2)
 *
 * Example 2:
 *
 * Input: people = [3,2,2,1], limit = 3
 * Output: 3
 * Explanation: 3 boats (1, 2), (2) and (3)
 *
 * Example 3:
 *
 * Input: people = [3,5,3,4], limit = 5
 * Output: 4
 * Explanation: 4 boats (3), (3), (4), (5)
 *
 * Constraints:
 *
 * - 1 <= people.length <= 5 * 10^4
 *
 * - 1 <= people[i] <= limit <= 3 * 10^4
 */
public class Solution0881_BoatsToSavePeople {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int boatsNeeded = 0;
        int lightIdx = 0;
        int heavyIdx = people.length-1;
        while (lightIdx <= heavyIdx) {
            if (people[lightIdx] + people[heavyIdx] <= limit) 
                lightIdx++;
            heavyIdx--;
            boatsNeeded++;
        }
        return boatsNeeded;
    }
}
