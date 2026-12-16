package leetcode.stacks_queues.lc_0346_moving_average_from_data_stream.java;

// Problem: 346. Moving Average from Data Stream
// Approach: 2 of 3 (Sliding Window with ArrayDeque)
// Source: https://leetcode.com

import java.util.ArrayDeque;
import java.util.Deque;

public class Solution0346_MovingAverageFromDataStream_Approach2 {
    /**
     * Given a stream of integers and a window size, calculate the moving average of all integers in the
     * sliding window.
     *
     * Time Complexity: O(1) per next() call
     * Space Complexity: O(size)
     */
    private final int size;
    private final Deque<Integer> queue;
    private double windowSum;

    public Solution0346_MovingAverageFromDataStream_Approach2(int size) {
        this.size = size;
        this.queue = new ArrayDeque<>();
        this.windowSum = 0.0;
    }

    public double next(int val) {
        if (queue.size() == size) {
            windowSum -= queue.pollFirst();
        }
        queue.offerLast(val);
        windowSum += val;

        return windowSum / queue.size();
    }
}
