package leetcode.stacks_queues.lc_0346_moving_average_from_data_stream.java;
// Problem: 346. Moving Average from Data Stream
// Approach: 3 of 3 (Circular Array - Optimal)
// Source: https://leetcode.com

/**
 * Given a stream of integers and a window size, calculate the moving average of all integers in the
 * sliding window.
 *
 * Time Complexity: O(1) per next() call
 * Space Complexity: O(size)
 */
public class Solution0346_MovingAverageFromDataStream_Approach3 {
    private final int[] window;
    private int count;
    private double windowSum;

    public Solution0346_MovingAverageFromDataStream_Approach3(int size) {
        this.window = new int[size];
        this.count = 0;
        this.windowSum = 0.0;
    }

    public double next(int val) {
        int idx = count % window.length;
        windowSum += val - window[idx];
        window[idx] = val;
        count++;

        return windowSum / Math.min(count, window.length);
    }
}
