package leetcode.binary_search.lc_0352_data_stream_as_disjoint_intervals.java;

// Problem: Data Stream as Disjoint Intervals
// Approach 1/2: Official Editorial #1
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
public class Solution0352_DataStreamAsDisjointIntervals_Approach1 {
    class SummaryRanges {
        private Set<Integer> values;
    
        public SummaryRanges() {
            values = new TreeSet<>();
        }
        
        public void addNum(int value) {
           values.add(value);
        }
        
        public int[][] getIntervals() {
            if (values.isEmpty()) {
                return new int[0][2];
            }
            List<int[]> intervals = new ArrayList<>();
            int left = -1, right = -1;
            for (Integer value : values) {
                if (left < 0) {
                    left = right = value;
                } else if (value == right + 1) {
                    right = value;
                } else {
                    intervals.add(new int[] {left, right});
                    left = right = value;
                } 
            }
            intervals.add(new int[] {left, right});
            return intervals.toArray(new int[0][]); 
        }
    }
}
