package leetcode.dp.lc_2100_find_good_days_to_rob_the_bank.java;

// Problem: Find Good Days to Rob the Bank
// Approach 2/2: The easiest one
// Source: https://leetcode.com/problems/find-good-days-to-rob-the-bank/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2100 - Find Good Days to Rob the Bank (Medium)
 *
 * You and a gang of thieves are planning on robbing a bank. You are given a 0-indexed integer array
 * security, where security[i] is the number of guards on duty on the i^th day. The days are numbered
 * starting from 0. You are also given an integer time.
 *
 * The i^th day is a good day to rob the bank if:
 *
 * - There are at least time days before and after the i^th day,
 *
 * - The number of guards at the bank for the time days before i are non-increasing, and
 *
 * - The number of guards at the bank for the time days after i are non-decreasing.
 *
 * More formally, this means day i is a good day to rob the bank if and only if security[i - time] >=
 * security[i - time + 1] >= ... >= security[i] <= ... <= security[i + time - 1] <= security[i + time].
 *
 * Return a list of all days (0-indexed) that are good days to rob the bank. The order that the days are
 * returned in does not matter.
 *
 * Example 1:
 *
 * Input: security = [5,3,3,3,5,6,2], time = 2
 * Output: [2,3]
 * Explanation:
 * On day 2, we have security[0] >= security[1] >= security[2] <= security[3] <= security[4].
 * On day 3, we have security[1] >= security[2] >= security[3] <= security[4] <= security[5].
 * No other days satisfy this condition, so days 2 and 3 are the only good days to rob the bank.
 *
 * Example 2:
 *
 * Input: security = [1,1,1,1,1], time = 0
 * Output: [0,1,2,3,4]
 * Explanation:
 * Since time equals 0, every day is a good day to rob the bank, so return every day.
 *
 * Example 3:
 *
 * Input: security = [1,2,3,4,5,6], time = 2
 * Output: []
 * Explanation:
 * No day has 2 days before it that have a non-increasing number of guards.
 * Thus, no day is a good day to rob the bank, so return an empty list.
 *
 * Constraints:
 *
 * - 1 <= security.length <= 10^5
 *
 * - 0 <= security[i], time <= 10^5
 */
public class Solution2100_FindGoodDaysToRobTheBank_Approach2 {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        // Arrays to store the count of consecutive non-increasing (decreasing) and non-decreasing days
        int[] incr = new int[security.length]; // Tracks increasing trend from right to left
        int[] decr = new int[security.length]; // Tracks decreasing trend from left to right
        
        // Initialize the first element of the decreasing array
        decr[0] = 0;

        // Compute the decreasing trend for each day
        for(int i = 1; i < security.length; i++){
            if(security[i] <= security[i - 1]){ 
                decr[i] = decr[i - 1] + 1; // Increment count if current is less than or equal to previous
            } else {
                decr[i] = 0; // Reset count if trend breaks
            }
        }

        // Initialize the last element of the increasing array
        incr[security.length - 1] = 0;

        // Compute the increasing trend for each day (from right to left)
        for(int j = security.length - 2; j >= 0; j--){
            if(security[j] <= security[j + 1]){
                incr[j] = incr[j + 1] + 1; // Increment count if current is less than or equal to next
            } else {
                incr[j] = 0; // Reset count if trend breaks
            }
        }

        // List to store the valid days to rob the bank
        List<Integer> ans = new ArrayList<>();

        // Iterate over days that have at least `time` days before and after them
        for(int i = time; i < security.length - time; i++){
            // A valid day must have `time` decreasing days before and `time` increasing days after
            if(decr[i] >= time && incr[i] >= time){
                ans.add(i); // Add the valid day to the list
            }
        }

        // Return the list of good days to rob the bank
        return ans;
    }
}
