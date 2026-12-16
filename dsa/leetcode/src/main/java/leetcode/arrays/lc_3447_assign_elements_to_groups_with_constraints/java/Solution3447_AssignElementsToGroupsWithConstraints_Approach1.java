package leetcode.arrays.lc_3447_assign_elements_to_groups_with_constraints.java;

// Problem: Assign Elements to Groups with Constraints
// Approach 1/3: Easiest Solution with Example Walkthrough
// Source: https://leetcode.com/problems/assign-elements-to-groups-with-constraints/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3447 - Assign Elements to Groups with Constraints (Medium)
 *
 * You are given an integer array groups, where groups[i] represents the size of the i^th group. You are
 * also given an integer array elements.
 *
 * Your task is to assign one element to each group based on the following rules:
 *
 * - An element at index j can be assigned to a group i if groups[i] is divisible by elements[j].
 *
 * - If there are multiple elements that can be assigned, assign the element with the smallest index j.
 *
 * - If no element satisfies the condition for a group, assign -1 to that group.
 *
 * Return an integer array assigned, where assigned[i] is the index of the element chosen for group i, or -1
 * if no suitable element exists.
 *
 * Note: An element may be assigned to more than one group.
 *
 * Example 1:
 *
 * Input: groups = [8,4,3,2,4], elements = [4,2]
 *
 * Output: [0,0,-1,1,0]
 *
 * Explanation:
 *
 * - elements[0] = 4 is assigned to groups 0, 1, and 4.
 *
 * - elements[1] = 2 is assigned to group 3.
 *
 * - Group 2 cannot be assigned any element.
 *
 * Example 2:
 *
 * Input: groups = [2,3,5,7], elements = [5,3,3]
 *
 * Output: [-1,1,0,-1]
 *
 * Explanation:
 *
 * - elements[1] = 3 is assigned to group 1.
 *
 * - elements[0] = 5 is assigned to group 2.
 *
 * - Groups 0 and 3 cannot be assigned any element.
 *
 * Example 3:
 *
 * Input: groups = [10,21,30,41], elements = [2,1]
 *
 * Output: [0,1,0,1]
 *
 * Explanation:
 *
 * elements[0] = 2 is assigned to the groups with even values, and elements[1] = 1 is assigned to the groups
 * with odd values.
 *
 * Constraints:
 *
 * - 1 <= groups.length <= 10^5
 *
 * - 1 <= elements.length <= 10^5
 *
 * - 1 <= groups[i] <= 10^5
 *
 * - 1 <= elements[i] <= 10^5
 */
public class Solution3447_AssignElementsToGroupsWithConstraints_Approach1 {
    public static int[] assignElements(int[] groups, int[] elements) {
            Map<Integer, Integer> elementIndexMap = new HashMap<>();
            for (int i = 0; i < elements.length; i++) {
                elementIndexMap.putIfAbsent(elements[i], i);
            }
    
            int[] result = new int[groups.length];
            for (int i = 0; i < groups.length; i++) {
                result[i] = findSmallestIndex(groups[i], elementIndexMap);
            }
            return result;
        }
    
        private static int findSmallestIndex(int groupSize, Map<Integer, Integer> elementIndexMap) {
            int minIndex = Integer.MAX_VALUE;
            for (int i = 1; i * i <= groupSize; i++) {
                if (groupSize % i == 0) {
                    if (elementIndexMap.containsKey(i)) {
                        minIndex = Math.min(minIndex, elementIndexMap.get(i));
                    }
                    if (i != groupSize / i && elementIndexMap.containsKey(groupSize / i)) {
                        minIndex = Math.min(minIndex, elementIndexMap.get(groupSize / i));
                    }
                }
            }
            return (minIndex == Integer.MAX_VALUE) ? -1 : minIndex;
        }
}
