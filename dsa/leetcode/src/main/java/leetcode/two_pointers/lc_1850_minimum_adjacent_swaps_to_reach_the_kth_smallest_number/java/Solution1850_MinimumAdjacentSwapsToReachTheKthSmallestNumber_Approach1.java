package leetcode.two_pointers.lc_1850_minimum_adjacent_swaps_to_reach_the_kth_smallest_number.java;

// Problem: Minimum Adjacent Swaps to Reach the Kth Smallest Number
// Approach 1/2: Java Clean Code || Beginner Friendly || Beats 82.76% ✅
// Source: https://leetcode.com/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1850 - Minimum Adjacent Swaps to Reach the Kth Smallest Number (Medium)
 *
 * You are given a string num, representing a large integer, and an integer k.
 *
 * We call some integer wonderful if it is a permutation of the digits in num and is greater in value than
 * num. There can be many wonderful integers. However, we only care about the smallest-valued ones.
 *
 * - For example, when num = "5489355142":
 *
 * - The 1^st smallest wonderful integer is "5489355214".
 *
 * - The 2^nd smallest wonderful integer is "5489355241".
 *
 * - The 3^rd smallest wonderful integer is "5489355412".
 *
 * - The 4^th smallest wonderful integer is "5489355421".
 *
 * Return the minimum number of adjacent digit swaps that needs to be applied to num to reach the k^th
 * smallest wonderful integer.
 *
 * The tests are generated in such a way that k^th smallest wonderful integer exists.
 *
 * Example 1:
 *
 * Input: num = "5489355142", k = 4
 * Output: 2
 * Explanation: The 4^th smallest wonderful number is "5489355421". To get this number:
 * - Swap index 7 with index 8: "5489355142" -> "5489355412"
 * - Swap index 8 with index 9: "5489355412" -> "5489355421"
 *
 * Example 2:
 *
 * Input: num = "11112", k = 4
 * Output: 4
 * Explanation: The 4^th smallest wonderful number is "21111". To get this number:
 * - Swap index 3 with index 4: "11112" -> "11121"
 * - Swap index 2 with index 3: "11121" -> "11211"
 * - Swap index 1 with index 2: "11211" -> "12111"
 * - Swap index 0 with index 1: "12111" -> "21111"
 *
 * Example 3:
 *
 * Input: num = "00123", k = 1
 * Output: 1
 * Explanation: The 1^st smallest wonderful number is "00132". To get this number:
 * - Swap index 3 with index 4: "00123" -> "00132"
 *
 * Constraints:
 *
 * - 2 <= num.length <= 1000
 *
 * - 1 <= k <= 1000
 *
 * - num only consists of digits.
 */
public class Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1 {
    public int getMinSwaps(String num, int k) {
        int [] nums = new int[num.length()];

        for(int i=0; i<num.length(); i++){
            nums[i] = num.charAt(i) - '0';
        }

        int [] kthSmallestPerm = findKthPermutation(nums.clone(), k);

        int minSwaps = findMinSwaps(nums, kthSmallestPerm);
        return minSwaps;

    }

    private int[] findKthPermutation(int [] arr, int k){
        while(k-->0){
            computeNextPerm(arr);
        }
        return arr;
    }
    private void computeNextPerm(int [] arr){
        int i = arr.length-2;

       // find the first element value which is smaller than next element breaks the non decreasing order from right
        while(i>=0 && arr[i] >= arr[i+1]) i--;

         //find index which is just greater than that index value
        if(i>=0){
            int j = arr.length-1;
            while(j>=0 && arr[i] >= arr[j]) j--;
            swaps(arr, i,j);
        }
        // we know that the right section is in decreasing order so we can revers it to get smallest permutation
        reverse(arr, i+1);
    }
    private void swaps(int [] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private void reverse(int [] arr, int i){
        int j = arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    private int findMinSwaps(int [] nums, int [] kthPermutation ){
        int i=0;
        int n = nums.length;

        int cntMinSwaps =0;

        while(i<n){

            // find the correct position of matched value
            int j = i;
            while(j< n && nums[i]  != kthPermutation[j]) j++;

            
            while(j>i){
                swaps(kthPermutation,j-1, j );
                cntMinSwaps++;
                j--;
            }
            i++;
        }
        return cntMinSwaps;

    }

}
