package leetcode.arrays.lc_1090_largest_values_from_labels.java;

// Problem: Largest Values From Labels
// Approach 1/3: EASIEST JAVA SOLUTION!!!
// Source: https://leetcode.com/problems/largest-values-from-labels/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1090 - Largest Values From Labels (Medium)
 *
 * You are given n item's value and label as two integer arrays values and labels. You are also given two
 * integers numWanted and useLimit.
 *
 * Your task is to find a subset of items with the maximum sum of their values such that:
 *
 * - The number of items is at most numWanted.
 *
 * - The number of items with the same label is at most useLimit.
 *
 * Return the maximum sum.
 *
 * Example 1:
 *
 * Input: values = [5,4,3,2,1], labels = [1,1,2,2,3], numWanted = 3, useLimit = 1
 *
 * Output: 9
 *
 * Explanation:
 *
 * The subset chosen is the first, third, and fifth items with the sum of values 5 + 3 + 1.
 *
 * Example 2:
 *
 * Input: values = [5,4,3,2,1], labels = [1,3,3,3,2], numWanted = 3, useLimit = 2
 *
 * Output: 12
 *
 * Explanation:
 *
 * The subset chosen is the first, second, and third items with the sum of values 5 + 4 + 3.
 *
 * Example 3:
 *
 * Input: values = [9,8,8,7,6], labels = [0,0,0,1,1], numWanted = 3, useLimit = 1
 *
 * Output: 16
 *
 * Explanation:
 *
 * The subset chosen is the first and fourth items with the sum of values 9 + 7.
 *
 * Constraints:
 *
 * - n == values.length == labels.length
 *
 * - 1 <= n <= 2 * 10^4
 *
 * - 0 <= values[i], labels[i] <= 2 * 10^4
 *
 * - 1 <= numWanted, useLimit <= n
 */
public class Solution1090_LargestValuesFromLabels_Approach1 {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int n = values.length;
        int arr[][]=new int[n][2];
        int map[]=new int[20001];
        for(int i=0;i<n;i++)
        {
            arr[i][0]=values[i];
            arr[i][1]=labels[i];

            map[labels[i]]++;
        }
        for(int i=0;i<n;i++)
        {
            map[labels[i]]=Math.min(map[labels[i]],useLimit);
        }
        Arrays.sort(arr,(a,b)->(a[0]-b[0]));
        int k = n;
        int sum=0;
        while(--k>=0 && numWanted>0)
        {
            int f = map[arr[k][1]];
            if(f>0)
            {
                sum+=arr[k][0];
                map[arr[k][1]]--;
                numWanted--;
            }
        }
        return sum;
    }
}
