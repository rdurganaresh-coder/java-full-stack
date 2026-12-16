package leetcode.trees.lc_2276_count_integers_in_intervals.java;

// Problem: Count Integers in Intervals
// Approach 1/1: Easy Java Solution Using TreeMap & Merging Overlapping Intervals || Beats 89% ||
// Source: https://leetcode.com/problems/count-integers-in-intervals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2276 - Count Integers in Intervals (Hard)
 *
 * Given an empty set of intervals, implement a data structure that can:
 *
 * - Add an interval to the set of intervals.
 *
 * - Count the number of integers that are present in at least one interval.
 *
 * Implement the CountIntervals class:
 *
 * - CountIntervals() Initializes the object with an empty set of intervals.
 *
 * - void add(int left, int right) Adds the interval [left, right] to the set of intervals.
 *
 * - int count() Returns the number of integers that are present in at least one interval.
 *
 * Note that an interval [left, right] denotes all the integers x where left <= x <= right.
 *
 * Example 1:
 *
 * Input
 * ["CountIntervals", "add", "add", "count", "add", "count"]
 * [[], [2, 3], [7, 10], [], [5, 8], []]
 * Output
 * [null, null, null, 6, null, 8]
 *
 * Explanation
 * CountIntervals countIntervals = new CountIntervals(); // initialize the object with an empty set of intervals.
 * countIntervals.add(2, 3);  // add [2, 3] to the set of intervals.
 * countIntervals.add(7, 10); // add [7, 10] to the set of intervals.
 * countIntervals.count();    // return 6
 *                            // the integers 2 and 3 are present in the interval [2, 3].
 *                            // the integers 7, 8, 9, and 10 are present in the interval [7, 10].
 * countIntervals.add(5, 8);  // add [5, 8] to the set of intervals.
 * countIntervals.count();    // return 8
 *                            // the integers 2 and 3 are present in the interval [2, 3].
 *                            // the integers 5 and 6 are present in the interval [5, 8].
 *                            // the integers 7 and 8 are present in the intervals [5, 8] and [7, 10].
 *                            // the integers 9 and 10 are present in the interval [7, 10].
 *
 * Constraints:
 *
 * - 1 <= left <= right <= 10^9
 *
 * - At most 10^5 calls in total will be made to add and count.
 *
 * - At least one call will be made to count.
 */
public class Solution2276_CountIntegersInIntervals {
    class CountIntervals {
        TreeMap<Integer, Integer> map; //Left and Right Margin of CountIntervals
        int totalCount; //Stores the unique integers from left to right
        public CountIntervals() {
            map = new TreeMap<>();
            totalCount = 0;
        }
        
        public void add(int left, int right) {
            //Find largest entry that is less than or equal to right to find overlapping interval
            Map.Entry<Integer, Integer> entry = map.floorEntry(right);
            while(entry != null && entry.getValue() >= left){
                int existingLeft = entry.getKey();
                int existingRight = entry.getValue();
                totalCount -= existingRight - existingLeft + 1;
                left = Math.min(existingLeft, left);
                right = Math.max(existingRight, right);
                //Remove existing one
                map.remove(existingLeft);
                //Initialize entry to next one lesser than newly created entry
                entry = map.floorEntry(right);
            }
            //At the end insert merged interval and update total count
            map.put(left, right);
            totalCount += right - left + 1;
        }
        
        public int count() {
            return totalCount;
        }
    }
    
    /**
     * Your CountIntervals object will be instantiated and called as such:
     * CountIntervals obj = new CountIntervals();
     * obj.add(left,right);
     * int param_2 = obj.count();
     */
}
