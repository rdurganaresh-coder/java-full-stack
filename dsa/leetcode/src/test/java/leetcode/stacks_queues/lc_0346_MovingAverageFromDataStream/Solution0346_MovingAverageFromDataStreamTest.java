package leetcode.stacks_queues.lc_0346_MovingAverageFromDataStream;

import leetcode.stacks_queues.lc_0346_moving_average_from_data_stream.java.Solution0346_MovingAverageFromDataStream_Approach2;
import leetcode.stacks_queues.lc_0346_moving_average_from_data_stream.java.Solution0346_MovingAverageFromDataStream_Approach3;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.function.IntToDoubleFunction;

import static org.junit.jupiter.api.Assertions.assertEquals;
/**
 * Unit tests for Moving Average from Data Stream (Approaches 1, 2, and 3).
 * Problem: 346. Moving Average from Data Stream - https://leetcode.com
 */
public class Solution0346_MovingAverageFromDataStreamTest {
    private static final double DELTA = 1e-5;

    private IntToDoubleFunction createStream(int approach, int size) {
        return switch (approach) {
            case 1 -> new Solution0346_MovingAverageFromDataStream_Approach1(size)::next;
            case 2 -> new Solution0346_MovingAverageFromDataStream_Approach2(size)::next;
            case 3 -> new Solution0346_MovingAverageFromDataStream_Approach3(size)::next;
            default -> throw new IllegalArgumentException("Unknown approach: " + approach);
        };
    }

    @ParameterizedTest(name = "Approach {0} - LeetCode Example 1")
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("Example 1: window size 3 with stream [1, 10, 3, 5]")
    void example1(int approach) {
        // Input:  ["MovingAverage", "next", "next", "next", "next"]
        //         [[3], [1], [10], [3], [5]]
        // Output: [null, 1.0, 5.5, 4.66667, 6.0]
        IntToDoubleFunction next = createStream(approach, 3);

        assertEquals(1.0, next.applyAsDouble(1), DELTA);
        assertEquals(5.5, next.applyAsDouble(10), DELTA);
        assertEquals(14.0 / 3.0, next.applyAsDouble(3), DELTA);
        assertEquals(6.0, next.applyAsDouble(5), DELTA);
    }

    @ParameterizedTest(name = "Approach {0} - Window Size 1")
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("Edge Case: window size 1 returns current element")
    void windowSizeOne(int approach) {
        IntToDoubleFunction next = createStream(approach, 1);

        assertEquals(4.0, next.applyAsDouble(4), DELTA);
        assertEquals(-2.0, next.applyAsDouble(-2), DELTA);
        assertEquals(0.0, next.applyAsDouble(0), DELTA);
    }

    @ParameterizedTest(name = "Approach {0} - Negative Numbers")
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("Edge Case: handles negative values properly")
    void negativeNumbers(int approach) {
        IntToDoubleFunction next = createStream(approach, 2);

        assertEquals(-5.0, next.applyAsDouble(-5), DELTA);
        assertEquals(-10.0, next.applyAsDouble(-15), DELTA);
        assertEquals(-5.0, next.applyAsDouble(5), DELTA);
    }
}
