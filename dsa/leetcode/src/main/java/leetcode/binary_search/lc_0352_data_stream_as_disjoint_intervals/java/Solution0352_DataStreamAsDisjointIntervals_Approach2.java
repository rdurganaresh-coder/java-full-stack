package leetcode.binary_search.lc_0352_data_stream_as_disjoint_intervals.java;

// Problem: Data Stream as Disjoint Intervals
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/data-stream-as-disjoint-intervals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #352 - Data Stream as Disjoint Intervals (Hard)
 *
 * Given a data stream input of non-negative integers a_1, a_2, ..., a_n, summarize the numbers seen so far
 * as a list of disjoint intervals.
 *
 * Implement the SummaryRanges class:
 *
 * - SummaryRanges() Initializes the object with an empty stream.
 *
 * - void addNum(int value) Adds the integer value to the stream.
 *
 * - int[][] getIntervals() Returns a summary of the integers in the stream currently as a list of disjoint
 * intervals [start_i, end_i]. The answer should be sorted by start_i.
 *
 * Example 1:
 *
 * Input
 * ["SummaryRanges", "addNum", "getIntervals", "addNum", "getIntervals", "addNum", "getIntervals", "addNum",
 * "getIntervals", "addNum", "getIntervals"]
 * [[], [1], [], [3], [], [7], [], [2], [], [6], []]
 * Output
 * [null, null, [[1, 1]], null, [[1, 1], [3, 3]], null, [[1, 1], [3, 3], [7, 7]], null, [[1, 3], [7, 7]],
 * null, [[1, 3], [6, 7]]]
 *
 * Explanation
 * SummaryRanges summaryRanges = new SummaryRanges();
 * summaryRanges.addNum(1);      // arr = [1]
 * summaryRanges.getIntervals(); // return [[1, 1]]
 * summaryRanges.addNum(3);      // arr = [1, 3]
 * summaryRanges.getIntervals(); // return [[1, 1], [3, 3]]
 * summaryRanges.addNum(7);      // arr = [1, 3, 7]
 * summaryRanges.getIntervals(); // return [[1, 1], [3, 3], [7, 7]]
 * summaryRanges.addNum(2);      // arr = [1, 2, 3, 7]
 * summaryRanges.getIntervals(); // return [[1, 3], [7, 7]]
 * summaryRanges.addNum(6);      // arr = [1, 2, 3, 6, 7]
 * summaryRanges.getIntervals(); // return [[1, 3], [6, 7]]
 *
 * Constraints:
 *
 * - 0 <= value <= 10^4
 *
 * - At most 3 * 10^4 calls will be made to addNum and getIntervals.
 *
 * - At most 10^2 calls will be made to getIntervals.
 *
 * Follow up: What if there are lots of merges and the number of disjoint intervals is small compared to the
 * size of the data stream?
 */
public class Solution0352_DataStreamAsDisjointIntervals_Approach2 {
    class SummaryRanges {
        private TreeMap<Integer, Integer> intervals;
    
        public SummaryRanges() {
            intervals = new TreeMap<>(); 
        }
        
        public void addNum(int value) {
            final Map.Entry<Integer, Integer> smallEntry = intervals.floorEntry(value); 
            int left = value, right = value;
            if (smallEntry != null) {
                final int previous = smallEntry.getValue();
                if (previous >= value) {
                    return;
                }
                if (previous == value - 1) {
                    left = smallEntry.getKey();
                }
            }
            final Map.Entry<Integer, Integer> maxEntry = intervals.higherEntry(value); 
            if (maxEntry != null && maxEntry.getKey() == value + 1) {
                right = maxEntry.getValue();
                intervals.remove(value + 1);
            }
            intervals.put(left, right);
        }
        
        public int[][] getIntervals() {
            final int[][] answer = new int[intervals.size()][2];
            int ind = 0;
            for (Map.Entry<Integer, Integer> entry : intervals.entrySet()) {
                answer[ind][0] = entry.getKey();
                answer[ind++][1] = entry.getValue();
            }
            return answer; 
        }
    }
}
