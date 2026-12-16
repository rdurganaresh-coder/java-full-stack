package leetcode.strings.lc_2418_sort_the_people.java;

// Problem: Sort the People
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/sort-the-people/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2418 - Sort the People (Easy)
 *
 * You are given an array of strings names, and an array heights that consists of distinct positive
 * integers. Both arrays are of length n.
 *
 * For each index i, names[i] and heights[i] denote the name and height of the i^th person.
 *
 * Return names sorted in descending order by the people's heights.
 *
 * Example 1:
 *
 * Input: names = ["Mary","John","Emma"], heights = [180,165,170]
 * Output: ["Mary","Emma","John"]
 * Explanation: Mary is the tallest, followed by Emma and John.
 *
 * Example 2:
 *
 * Input: names = ["Alice","Bob","Bob"], heights = [155,185,150]
 * Output: ["Bob","Alice","Bob"]
 * Explanation: The first Bob is the tallest, followed by Alice and the second Bob.
 *
 * Constraints:
 *
 * - n == names.length == heights.length
 *
 * - 1 <= n <= 10^3
 *
 * - 1 <= names[i].length <= 20
 *
 * - 1 <= heights[i] <= 10^5
 *
 * - names[i] consists of lower and upper case English letters.
 *
 * - All the values of heights are distinct.
 */
public class Solution2418_SortThePeople_Approach3 {

    public String[] sortPeople(String[] names, int[] heights) {
        int numberOfPeople = names.length;

        // Create an array of indices
        Integer[] sortedIndices = new Integer[numberOfPeople];
        for (int i = 0; i < numberOfPeople; i++) {
            sortedIndices[i] = i;
        }

        // Sort indices based on heights in descending order
        Arrays.sort(sortedIndices, (a, b) -> heights[b] - heights[a]);

        // Apply the sorted indices to rearrange names
        String[] sortedNames = new String[numberOfPeople];
        for (int i = 0; i < numberOfPeople; i++) {
            sortedNames[i] = names[sortedIndices[i]];
        }

        return sortedNames;
    }
}
