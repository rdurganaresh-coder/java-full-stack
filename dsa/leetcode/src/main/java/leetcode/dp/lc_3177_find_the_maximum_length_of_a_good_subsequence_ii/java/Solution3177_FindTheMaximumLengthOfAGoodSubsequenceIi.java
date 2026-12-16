package leetcode.dp.lc_3177_find_the_maximum_length_of_a_good_subsequence_ii.java;

// Problem: Find the Maximum Length of a Good Subsequence II
// Approach 1/1: Easy Transition from O(n*n*k) to O(n*k)
// Source: https://leetcode.com/problems/find-the-maximum-length-of-a-good-subsequence-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3177 - Find the Maximum Length of a Good Subsequence II (Hard)
 *
 * You are given an integer array nums and a non-negative integer k. A sequence of integers seq is called
 * good if there are at most k indices i in the range [0, seq.length - 2] such that seq[i] != seq[i + 1].
 *
 * Return the maximum possible length of a good subsequence of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,1,1,3], k = 2
 *
 * Output: 4
 *
 * Explanation:
 *
 * The maximum length subsequence is [1,2,1,1,3].
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,5,1], k = 0
 *
 * Output: 2
 *
 * Explanation:
 *
 * The maximum length subsequence is [1,2,3,4,5,1].
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5 * 10^3
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 0 <= k <= min(50, nums.length)
 */
public class Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi {
    public int maximumLength(int[] nums, int k) {
        int n = nums.length;

        /*
        dp[x][y] -> tracks number of good subsequence ending at index 'x' with 
                    'y' unequal pairs
        */
        int[][] dp = new int[n][k + 1];

        /* keeps track of last occurence of each element ans is also used to check if 
        an element was already considered previously */
        HashMap<Integer, Integer> lastOccurence = new HashMap<>();

        //keeps track of maxlength achieved when there were 'x' unequal pairs
        int[] maxLengthWith_X_UnequalPairs = new int[k + 1];


        // Base case: the first number itself is a subsequence with zero unequal pairs
        dp[0][0] = 1;

        lastOccurence.put(nums[0], 0);

        maxLengthWith_X_UnequalPairs[0] = 1;
         
        /*  
        We will consider 2 cases for each dp state:
            1) If element has already occured, then we add the curr element to the seq
               where the lastOccurence (variable lastOcc and map are used for this) of 
               the currElem as occured.
            2)  Now, the second case is we add this number to any sequence where p < k
                and then update p + 1 with the longest sequence(procedure written in
                the loop
        */
        for (int i = 1; i < n; i++) {
            int val = nums[i];
            dp[i][0] = 1;

            /* This variable is used to track maxPossible changes possible till 'i'th 
             element.*/
            int maxPossibleP = Math.min(i, k);

            /* 
                case1: If number is found in map then
                add the number to sequence of the last occurence of that number
                We need to do this for all the sequences from 0 -> maxPossibleP
            */
            if (lastOccurence.containsKey(val)) {
                int lastOcc = lastOccurence.get(val);

                for (int p = 0; p <= maxPossibleP; p++) {
                    dp[i][p] = Math.max(dp[i][p], dp[lastOcc][p] + 1);
                }
            }
            lastOccurence.put(nums[i], i);


            // 2. Append this number to a previous different number
            for (int p = 0; p < maxPossibleP; p++) {
                /*
                Case 2:
                So now we add our curr element to a sequence where 
                the previous element was different, thereby increasing 
                the count of unequal pairs (p + 1). This means we take 
                the best length achieved so far with 'p' unequal pairs 
                and extend it by adding this new element.
                */
                dp[i][p + 1] = Math.max(dp[i][p + 1], maxLengthWith_X_UnequalPairs[p] + 1);
            }

            //update out maxLengthWith_X_UnequalPairs array every time
            for (int p = 0; p <= maxPossibleP; p++) {
                maxLengthWith_X_UnequalPairs[p] = Math.max(maxLengthWith_X_UnequalPairs[p], dp[i][p]);
            }
        }
        int ans = 0;
        for (int i = 0; i <= k; i++) {
            ans = Math.max(ans, maxLengthWith_X_UnequalPairs[i]);
        }
        return ans;

    }
}
