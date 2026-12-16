package leetcode.dp.lc_1359_count_all_valid_pickup_and_delivery_options.java;

// Problem: Count All Valid Pickup and Delivery Options
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/count-all-valid-pickup-and-delivery-options/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1359 - Count All Valid Pickup and Delivery Options (Hard)
 *
 * Given n orders, each order consists of a pickup and a delivery service.
 *
 * Count all valid pickup/delivery possible sequences such that delivery(i) is always after of pickup(i).
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: 1
 * Explanation: Unique order (P1, D1), Delivery 1 always is after of Pickup 1.
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: 6
 * Explanation: All possible orders:
 * (P1,P2,D1,D2), (P1,P2,D2,D1), (P1,D1,P2,D2), (P2,P1,D1,D2), (P2,P1,D2,D1) and (P2,D2,P1,D1).
 * This is an invalid order (P1,D2,P2,D1) because Pickup 2 is after of Delivery 2.
 *
 * Example 3:
 *
 * Input: n = 3
 * Output: 90
 *
 * Constraints:
 *
 * - 1 <= n <= 500
 */
public class Solution1359_CountAllValidPickupAndDeliveryOptions {
    public int countOrders(int n) {
        int MOD = (int) 1e9 + 7;
        int slots = 2*n;
        long res = 1;

        while(slots > 0){
            int valid_choices = slots*(slots - 1)/2;
            res = (res * valid_choices) % MOD;
            slots -= 2;
        }
        return (int)res;
    }
}
