package leetcode.arrays.lc_1053_previous_permutation_with_one_swap.java;

// Problem: Previous Permutation With One Swap
// Approach 1/3: using pq
// Source: https://leetcode.com/problems/previous-permutation-with-one-swap/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1053 - Previous Permutation With One Swap (Medium)
 *
 * Given an array of positive integers arr (not necessarily distinct), return the lexicographically largest
 * permutation that is smaller than arr, that can be made with exactly one swap. If it cannot be done, then
 * return the same array.
 *
 * Note that a swap exchanges the positions of two numbers arr[i] and arr[j]
 *
 * Example 1:
 *
 * Input: arr = [3,2,1]
 * Output: [3,1,2]
 * Explanation: Swapping 2 and 1.
 *
 * Example 2:
 *
 * Input: arr = [1,1,5]
 * Output: [1,1,5]
 * Explanation: This is already the smallest permutation.
 *
 * Example 3:
 *
 * Input: arr = [1,9,4,6,7]
 * Output: [1,7,4,6,9]
 * Explanation: Swapping 9 and 7.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^4
 *
 * - 1 <= arr[i] <= 10^4
 */
public class Solution1053_PreviousPermutationWithOneSwap_Approach1 {
    public int[] prevPermOpt1(int[] arr) {
        int n= arr.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->
        {
            if(a[0]==b[0]){
                return Integer.compare(a[1],b[1]);
            }
            return Integer.compare(b[0],a[0]);
        });
        pq.offer(new int[]{arr[n-1],n-1});
        for(int i=n-2;i>=0;i--){
            if(arr[i]>arr[i+1]){
                while(!pq.isEmpty()&&arr[i]<=pq.peek()[0]){
                    pq.poll();
                }
                if(pq.isEmpty())continue;
                int t = arr[i];
                arr[i]=pq.peek()[0];
                arr[pq.peek()[1]]=t;
                break;
            }
            pq.offer(new int[]{arr[i],i});    
        }
        return arr;
    }
}
