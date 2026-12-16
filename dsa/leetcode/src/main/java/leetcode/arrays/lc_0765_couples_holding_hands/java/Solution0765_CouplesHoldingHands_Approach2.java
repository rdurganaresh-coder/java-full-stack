package leetcode.arrays.lc_0765_couples_holding_hands.java;

// Problem: Couples Holding Hands
// Approach 2/3: Brute Force -> DSU | Java | Explaination 
// Source: https://leetcode.com/problems/couples-holding-hands/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #765 - Couples Holding Hands (Hard)
 *
 * There are n couples sitting in 2n seats arranged in a row and want to hold hands.
 *
 * The people and seats are represented by an integer array row where row[i] is the ID of the person sitting
 * in the i^th seat. The couples are numbered in order, the first couple being (0, 1), the second couple
 * being (2, 3), and so on with the last couple being (2n - 2, 2n - 1).
 *
 * Return the minimum number of swaps so that every couple is sitting side by side. A swap consists of
 * choosing any two people, then they stand up and switch seats.
 *
 * Example 1:
 *
 * Input: row = [0,2,1,3]
 * Output: 1
 * Explanation: We only need to swap the second (row[1]) and third (row[2]) person.
 *
 * Example 2:
 *
 * Input: row = [3,2,0,1]
 * Output: 0
 * Explanation: All couples are already seated side by side.
 *
 * Constraints:
 *
 * - 2n == row.length
 *
 * - 2 <= n <= 30
 *
 * - 0 <= row[i] < 2n
 *
 * - All the elements of row are unique.
 */
public class Solution0765_CouplesHoldingHands_Approach2 {
    public int minSwapsCouples(int[] nums) {
        int n = nums.length, i = 0, j = 0, cnt = 0; 
        while(i<n){
            int p1 = nums[i], p2 = (p1%2==0) ? p1+1 : p1-1;
            j = i+1;
            if(nums[j]!=p2){
                for(int k=j; k<n; k++){
                    if(nums[k]==p2){
                        swap(nums, j, k); cnt++;
                    }
                }
            }
            i += 2;
        }
        return cnt;
    }
    void swap(int[] arr, int i, int j){
        int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
    }
}
