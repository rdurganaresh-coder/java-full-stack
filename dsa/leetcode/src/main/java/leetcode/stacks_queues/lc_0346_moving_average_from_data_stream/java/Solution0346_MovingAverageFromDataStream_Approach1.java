package leetcode.stacks_queues.lc_0346_moving_average_from_data_stream.java;

// Problem: 346. Moving Average from Data Stream
// Approach: 1 of 3 (ArrayList Brute Force)
// Source: https://leetcode.com

import java.util.ArrayList;
import java.util.List;

public class Solution0346_MovingAverageFromDataStream_Approach1 {

    /**
     * Given a stream of integers and a window size, calculate the moving average of all integers in the
     * sliding window.
     *
     * Implement the MovingAverage class:
     * - MovingAverage(int size) Initializes the object with the size of the window size.
     * - double next(int val) Returns the moving average of the last size values of the stream.
     *
     * Time Complexity: O(size) per next() call
     * Space Complexity: O(N) where N is the total number of calls
     */
    public class Solution0346MovingAverageFromDataStreamApproach1 {
        private final int size;
        private final List<Integer> stream;

        public Solution0346MovingAverageFromDataStreamApproach1(int size) {
            this.size = size;
            this.stream = new ArrayList<>();
        }

        public double next(int val) {
            stream.add(val);
            int windowSum = 0;
            int start = Math.max(0, stream.size() - size);

            for (int i = start; i < stream.size(); i++) {
                windowSum += stream.get(i);
            }

            return (double) windowSum / Math.min(stream.size(), size);
        }
    }
}
