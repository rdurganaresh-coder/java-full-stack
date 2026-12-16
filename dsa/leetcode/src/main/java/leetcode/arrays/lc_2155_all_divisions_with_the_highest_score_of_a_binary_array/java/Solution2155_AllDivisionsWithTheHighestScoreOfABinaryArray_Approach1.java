package leetcode.arrays.lc_2155_all_divisions_with_the_highest_score_of_a_binary_array.java;

// Problem: All Divisions With the Highest Score of a Binary Array
// Approach 1/2: 🚀 Prefix Zeros + Suffix Ones | O(n) Time, O(n) Space
// Source: https://leetcode.com/problems/all-divisions-with-the-highest-score-of-a-binary-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2155 - All Divisions With the Highest Score of a Binary Array (Medium)
 *
 * You are given a 0-indexed binary array nums of length n. nums can be divided at index i (where 0 <= i <=
 * n) into two arrays (possibly empty) nums_left and nums_right:
 *
 * - nums_left has all the elements of nums between index 0 and i - 1 (inclusive), while nums_right has all
 * the elements of nums between index i and n - 1 (inclusive).
 *
 * - If i == 0, nums_left is empty, while nums_right has all the elements of nums.
 *
 * - If i == n, nums_left has all the elements of nums, while nums_right is empty.
 *
 * The division score of an index i is the sum of the number of 0's in nums_left and the number of 1's in
 * nums_right.
 *
 * Return all distinct indices that have the highest possible division score. You may return the answer in
 * any order.
 *
 * Example 1:
 *
 * Input: nums = [0,0,1,0]
 * Output: [2,4]
 * Explanation: Division at index
 * - 0: nums_left is []. nums_right is [0,0,1,0]. The score is 0 + 1 = 1.
 * - 1: nums_left is [0]. nums_right is [0,1,0]. The score is 1 + 1 = 2.
 * - 2: nums_left is [0,0]. nums_right is [1,0]. The score is 2 + 1 = 3.
 * - 3: nums_left is [0,0,1]. nums_right is [0]. The score is 2 + 0 = 2.
 * - 4: nums_left is [0,0,1,0]. nums_right is []. The score is 3 + 0 = 3.
 * Indices 2 and 4 both have the highest possible division score 3.
 * Note the answer [4,2] would also be accepted.
 *
 * Example 2:
 *
 * Input: nums = [0,0,0]
 * Output: [3]
 * Explanation: Division at index
 * - 0: nums_left is []. nums_right is [0,0,0]. The score is 0 + 0 = 0.
 * - 1: nums_left is [0]. nums_right is [0,0]. The score is 1 + 0 = 1.
 * - 2: nums_left is [0,0]. nums_right is [0]. The score is 2 + 0 = 2.
 * - 3: nums_left is [0,0,0]. nums_right is []. The score is 3 + 0 = 3.
 * Only index 3 has the highest possible division score 3.
 *
 * Example 3:
 *
 * Input: nums = [1,1]
 * Output: [0]
 * Explanation: Division at index
 * - 0: nums_left is []. nums_right is [1,1]. The score is 0 + 2 = 2.
 * - 1: nums_left is [1]. nums_right is [1]. The score is 0 + 1 = 1.
 * - 2: nums_left is [1,1]. nums_right is []. The score is 0 + 0 = 0.
 * Only index 0 has the highest possible division score 2.
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^5
 *
 * - nums[i] is either 0 or 1.
 */
public class Solution2155_AllDivisionsWithTheHighestScoreOfABinaryArray_Approach1 {
    public List<Integer> maxScoreIndices(int[] nums) {
        int n = nums.length;
        int[] left = new int[n + 1];
        int[] right = new int[n + 1];
        int[] div = new int[n + 1];
        int max = -1;
        ArrayList<Integer> result = new ArrayList<>();
        int cnt = 0;
        int curr = 0;
        int idx = 0;
        for (int num : nums){
            left[idx++] = cnt;
            if (num == 0) cnt++;
        }
        if (nums[n - 1] == 0){
            left[n] = cnt;
        }
        else{
            left[n] = left[n - 1];
        }
        cnt = 0;
        // System.out.println(Arrays.toString(left));
        for (int i = n;i > 0;i--){
            right[i] = cnt;
            if (nums[i - 1] == 1) cnt++;
        }
        if (nums[0] == 1){
            right[0] = cnt;
        }
        else{
            right[0] = right[1];
        }
        // System.out.println(Arrays.toString(right));
        for (int i = 0; i <= n;i++){
            curr = left[i] + right[i];
            div[i] = curr;
            max = Math.max(max,curr);
        }
        // System.out.println(Arrays.toString(div));
        // System.out.println(max);
        for (int i = 0; i <= n;i++){
            if (div[i] == max) result.add(i);
        }
        return result;
    }
}
