package leetcode.dp.lc_1787_make_the_xor_of_all_segments_equal_to_zero.java;

// Problem: Make the XOR of All Segments Equal to Zero
// Approach 2/2: Indices in same residue class mod k must have the same value.
// Source: https://leetcode.com/problems/make-the-xor-of-all-segments-equal-to-zero/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1787 - Make the XOR of All Segments Equal to Zero (Hard)
 *
 * You are given an array nums and an integer k. The XOR of a segment [left, right] where left <= right is
 * the XOR of all the elements with indices between left and right, inclusive: nums[left] XOR nums[left+1]
 * XOR ... XOR nums[right].
 *
 * Return the minimum number of elements to change in the array such that the XOR of all segments of size k
 * is equal to zero.
 *
 * Example 1:
 *
 * Input: nums = [1,2,0,3,0], k = 1
 * Output: 3
 * Explanation: Modify the array from [1,2,0,3,0] to from [0,0,0,0,0].
 *
 * Example 2:
 *
 * Input: nums = [3,4,5,2,1,7,3,4,7], k = 3
 * Output: 3
 * Explanation: Modify the array from [3,4,5,2,1,7,3,4,7] to [3,4,7,3,4,7,3,4,7].
 *
 * Example 3:
 *
 * Input: nums = [1,2,4,1,2,5,1,2,6], k = 3
 * Output: 3
 * Explanation: Modify the array from [1,2,4,1,2,5,1,2,6] to [1,2,3,1,2,3,1,2,3].
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 2000
 *
 * - 0 <= nums[i] < 2^10
 */
public class Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2 {
    public int minChanges(int[] nums, int k) {
          /*only way to make xor = 0 is y xor y, 
          so need nums[left] = nums[right+1] for all segments, 
          as when nums[left] leaves the xor winddow aand look at tnextt from left+1 to right+1, 
          this also must be 0 and if original window xor was 0, then nums[left] = nums[right+1].
          This is for all values that leave tthe xor window at sum point so for all indices < n-k

          so for all i < n-k, need nums[i] = nums[i+k]
          all values with indices in the same congruence class modulo k must be the same
          the xor of every congruence classes value together must be 0.

          every congruence/residue class will appear floor(n/k) or floor(n/k) + 1 times inn the array
          to minimize changes, we waant to minimizes changes to congruencee class values from their originals.
          can keep a count of every number that occurs for each congruence class cnt[i][num] where i is congruence, and num is some number to retrieve its count
          the "cost" of channging an individual congruence class to a given int num is count of total = floor((n + k - i - 1)/k) minus the count of curr num .
          So cost of changing to num = 1 + floor((n-i-1)/k) - cnt[i][num]
          since nums are initially bounded within first 10 bits, there is neveer any reason to exceed this, as it introduces unnecessary bits which in the best case would be just 
          as efficientt as not introducing them, as could just introduce more to cancel each other but wouldn't help with lower aalready present bits.

          So every inndex can go between 0 <= num < 2^10. This gives 1024 differentt change possibilities for each index.

          if prrocess chhanges from congruence class 0 up, can store a mask representign xor of different change states which will 
          end up determining the final change state

          let dp[i][mask] = the min cost of reaching cumXor mask from congruence class 0 to i-1
          dp[i+1][mask] = MIN(dp[i][mask ^ num] + cost of changing ith res class to num) (min over all nums)
          this requires the min over all different nums, which would be an eextra 1024 ops leading to O(1024^2 * k), very expensive, ideally reduce search space. 
          
          Observe: for most values, the cost of changing should be the same, that is the size of the entire residue class (as most values aappear never in residue class
          so cost of change is simply dp[i][mask ^ num] + residue class size of i, as all elements are changing to num)

          The exceptions to this are the values that do appear in the residue class.
          Since size is on order of n/k, there are on the order of n/k possible exceptions per class in worst case.

          This means can set a sort of default for dp[i+1][mask] as ith residue class size + MIN(dp[i][mask] for all possible masks), then 
          only have to iterate through O(n/k) values that could appear in ith residue class

            if maintain the min for a dp[i] state across all masks (easy enough in extra simple O(1024) compute per itr, adding up to 
            total of O(k*1024) comppute (much better than k*1024^2)), then only have to do the extra O(n/k) iterations

            this gives O(k*1024 + (n/k)*1024*k) = O(k*1024 + n*1024), since k <= n, this is O(n*1024).
            
            thus have worst case complexity O(n*1024)
        
          */

        int n = nums.length;
        int[][] cnt = new int[k][1024];
        int[][] numsInResidueClass = new int[k][n/k + 2];
        for(int i = 0; i < n; i++) {
            cnt[i % k][nums[i]]++;
        }
        
        for(int i = 0; i < k; i++) {
            int idx = 0;
            for(int num = 0; num < 1024; num++) {
                if(cnt[i][num] == 0) continue;
                numsInResidueClass[i][idx++] = num;
            }
            numsInResidueClass[i][idx] = -1; //mark end of nums in class (so can exit after iterated to this point)
        }


        int[][] dp = new int[2][1024];
        Arrays.fill(dp[0], (int)1e9);
        dp[0][0] = 0;
        int min = 0;
        for(int i = 0; i < k; i++) {
            int classSize = 1 + (n-i-1)/k;
            int currMin = Integer.MAX_VALUE;
            for(int mask = 0; mask < 1024; mask++) {
                dp[1][mask] = min + classSize;
                for(int num : numsInResidueClass[i]) {
                    if(num == -1) break;
                    dp[1][mask] = Math.min(dp[1][mask], dp[0][mask ^ num] + classSize - cnt[i][num]);
                }
                currMin = Math.min(currMin, dp[1][mask]);
            }
            int[] temp = dp[1];
            dp[1] = dp[0];
            dp[0] = temp;
            min = currMin;
        }

        return dp[0][0];
    }
}
