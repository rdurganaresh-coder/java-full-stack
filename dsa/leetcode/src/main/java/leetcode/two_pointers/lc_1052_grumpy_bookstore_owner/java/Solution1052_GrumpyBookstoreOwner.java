package leetcode.two_pointers.lc_1052_grumpy_bookstore_owner.java;

// Problem: Grumpy Bookstore Owner
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/grumpy-bookstore-owner/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1052 - Grumpy Bookstore Owner (Medium)
 *
 * There is a bookstore owner that has a store open for n minutes. You are given an integer array customers
 * of length n where customers[i] is the number of the customers that enter the store at the start of the
 * i^th minute and all those customers leave after the end of that minute.
 *
 * During certain minutes, the bookstore owner is grumpy. You are given a binary array grumpy where
 * grumpy[i] is 1 if the bookstore owner is grumpy during the i^th minute, and is 0 otherwise.
 *
 * When the bookstore owner is grumpy, the customers entering during that minute are not satisfied.
 * Otherwise, they are satisfied.
 *
 * The bookstore owner knows a secret technique to remain not grumpy for minutes consecutive minutes, but
 * this technique can only be used once.
 *
 * Return the maximum number of customers that can be satisfied throughout the day.
 *
 * Example 1:
 *
 * Input: customers = [1,0,1,2,1,1,7,5], grumpy = [0,1,0,1,0,1,0,1], minutes = 3
 *
 * Output: 16
 *
 * Explanation:
 *
 * The bookstore owner keeps themselves not grumpy for the last 3 minutes.
 *
 * The maximum number of customers that can be satisfied = 1 + 1 + 1 + 1 + 7 + 5 = 16.
 *
 * Example 2:
 *
 * Input: customers = [1], grumpy = [0], minutes = 1
 *
 * Output: 1
 *
 * Constraints:
 *
 * - n == customers.length == grumpy.length
 *
 * - 1 <= minutes <= n <= 2 * 10^4
 *
 * - 0 <= customers[i] <= 1000
 *
 * - grumpy[i] is either 0 or 1.
 */
public class Solution1052_GrumpyBookstoreOwner {

    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int n = customers.length;
        int unrealizedCustomers = 0;

        // Calculate initial number of unrealized customers in first 'minutes' window
        for (int i = 0; i < minutes; i++) {
            unrealizedCustomers += customers[i] * grumpy[i];
        }

        int maxUnrealizedCustomers = unrealizedCustomers;

        // Slide the 'minutes' window across the rest of the customers array
        for (int i = minutes; i < n; i++) {
            // Add the current minute's unsatisfied customers if the owner is grumpy
            // and remove the customers that are out of the current window
            unrealizedCustomers += customers[i] * grumpy[i];
            unrealizedCustomers -= customers[i - minutes] * grumpy[i - minutes];

            // Update the maximum unrealized customers
            maxUnrealizedCustomers = Math.max(
                maxUnrealizedCustomers,
                unrealizedCustomers
            );
        }

        // Start with maximum possible satisfied customers due to secret technique
        int totalCustomers = maxUnrealizedCustomers;

        // Add the satisfied customers during non-grumpy minutes
        for (int i = 0; i < customers.length; i++) {
            totalCustomers += customers[i] * (1 - grumpy[i]);
        }

        // Return the maximum number of satisfied customers
        return totalCustomers;
    }
}
