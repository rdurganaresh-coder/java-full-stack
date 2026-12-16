package leetcode.heaps.lc_1094_car_pooling.java;

// Problem: Car Pooling
// Approach 1/2: 🚗 Car Pooling – Smart Capacity Check! 🔥
// Source: https://leetcode.com/problems/car-pooling/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1094 - Car Pooling (Medium)
 *
 * There is a car with capacity empty seats. The vehicle only drives east (i.e., it cannot turn around and
 * drive west).
 *
 * You are given the integer capacity and an array trips where trips[i] = [numPassengers_i, from_i, to_i]
 * indicates that the i^th trip has numPassengers_i passengers and the locations to pick them up and drop
 * them off are from_i and to_i respectively. The locations are given as the number of kilometers due east
 * from the car's initial location.
 *
 * Passengers are dropped off before new passengers are picked up at the same location. At every point along
 * the route, the total number of passengers in the car must not exceed capacity.
 *
 * Return true if it is possible to pick up and drop off all passengers for all the given trips, or false
 * otherwise.
 *
 * Example 1:
 *
 * Input: trips = [[2,1,5],[3,3,7]], capacity = 4
 * Output: false
 * Explanation:
 * At kilometer 1, 2 passengers are picked up, so the car holds 2.
 * At kilometer 3, 3 more are picked up, so the car holds 5.
 * Since 5 > capacity = 4, the trips cannot all be completed.
 *
 * Example 2:
 *
 * Input: trips = [[2,1,5],[3,3,7]], capacity = 5
 * Output: true
 * Explanation:
 * At kilometer 1, the car holds 2 passengers.
 * At kilometer 3, the car holds 5 passengers.
 * At kilometer 5, the first 2 are dropped off, so the car holds 3.
 * At kilometer 7, the last 3 are dropped off, so the car holds 0.
 * The maximum occupancy is 5, which never exceeds capacity = 5.
 *
 * Constraints:
 *
 * - 1 <= trips.length <= 1000
 *
 * - trips[i].length == 3
 *
 * - 1 <= numPassengers_i <= 100
 *
 * - 0 <= from_i < to_i <= 1000
 *
 * - 1 <= capacity <= 10^5
 */
public class Solution1094_CarPooling_Approach1 {
    public boolean carPooling(int[][] trips, int capacity) {
        int n = trips.length;
        int[] dist = new int[1002];
        for(int i = 0; i<n; i++){
            dist[trips[i][1]] += trips[i][0];
            dist[trips[i][2]] -= trips[i][0];
        }
        int currPassengers = 0;
        for(int i = 0; i<1002; i++){
            currPassengers += dist[i];
            if(currPassengers>capacity) return false;
        }
        return true;
    }
}
