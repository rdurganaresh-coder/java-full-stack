package leetcode.heaps.lc_0658_find_k_closest_elements.java;

// Problem: Find K Closest Elements
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/find-k-closest-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #658 - Find K Closest Elements (Medium)
 *
 * Given a sorted integer array arr, two integers k and x, return the k closest integers to x in the array.
 * The result should also be sorted in ascending order.
 *
 * An integer a is closer to x than an integer b if:
 *
 * - |a - x| < |b - x|, or
 *
 * - |a - x| == |b - x| and a < b
 *
 * Example 1:
 *
 * Input: arr = [1,2,3,4,5], k = 4, x = 3
 *
 * Output: [1,2,3,4]
 *
 * Example 2:
 *
 * Input: arr = [1,1,2,3,4,5], k = 4, x = -1
 *
 * Output: [1,1,2,3]
 *
 * Constraints:
 *
 * - 1 <= k <= arr.length
 *
 * - 1 <= arr.length <= 10^4
 *
 * - arr is sorted in ascending order.
 *
 * - -10^4 <= arr[i], x <= 10^4
 */
public class Solution0658_FindKClosestElements {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l =0;
        int r = arr.length -k;
        List<Integer> result = new ArrayList<>();
        while( l < r){
            int m = (l+r) /2;
            if(x - arr[m] > arr[m+k] -x ){ //right is closer
                l = m+1;
            }else{ //left is closer
                r =m;
            }
        }
        for(int i =l; i < l+k; i++){ //build the solution list
            result.add(arr[i]);
        }
        return result;
    }
}
