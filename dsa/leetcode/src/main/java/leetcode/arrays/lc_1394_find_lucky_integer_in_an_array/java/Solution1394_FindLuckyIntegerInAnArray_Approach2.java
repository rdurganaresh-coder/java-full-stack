package leetcode.arrays.lc_1394_find_lucky_integer_in_an_array.java;

// Problem: Find Lucky Integer in an Array
// Approach 2/3: 2 Methods: QuickSort(O(nLogn)) <-- Slower and CountSort(O(n+k))<--Faster
// Source: https://leetcode.com/problems/find-lucky-integer-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1394 - Find Lucky Integer in an Array (Easy)
 *
 * Given an array of integers arr, a lucky integer is an integer that has a frequency in the array equal to
 * its value.
 *
 * Return the largest lucky integer in the array. If there is no lucky integer return -1.
 *
 * Example 1:
 *
 * Input: arr = [2,2,3,4]
 * Output: 2
 * Explanation: The only lucky number in the array is 2 because frequency[2] == 2.
 *
 * Example 2:
 *
 * Input: arr = [1,2,2,3,3,3]
 * Output: 3
 * Explanation: 1, 2 and 3 are all lucky numbers, return the largest of them.
 *
 * Example 3:
 *
 * Input: arr = [2,2,2,3,3]
 * Output: -1
 * Explanation: There are no lucky numbers in the array.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 500
 *
 * - 1 <= arr[i] <= 500
 */
public class Solution1394_FindLuckyIntegerInAnArray_Approach2 {
    public int findLucky(int[] arr) {
/* Method 1: Quick Sort

        Arrays.sort(arr);
        int curr = 0, count = 0;

        for(int i=arr.length-1;i>=0;i--){
            if(i == arr.length-1){
                curr = arr[i];
                count = 1;
            } else {
                if(arr[i] != curr){
                    if(count == curr)return count;
                    curr = arr[i];
                    count = 1;
                } else count++;
            }

            System.out.println(curr + " " + count);
        }
        
        if(count == curr)return count;

        return -1;
        */

/* Method 2: Counting Sort
        if(arr == null || arr.length == 0)return -1;

        int[]freq = new int[501];
        int max = Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            freq[arr[i]]++;
            max = Math.max(max, arr[i]);
        }

        for(int i = max;i>=1;i--){
            if(freq[i] == i)return i;
        }

        return -1;
*/
    }
}
