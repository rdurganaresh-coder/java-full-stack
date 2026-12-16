package leetcode.trees.lc_1687_delivering_boxes_from_storage_to_ports.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1687_DeliveringBoxesFromStorageToPorts}.
 * Problem: Delivering Boxes from Storage to Ports - https://leetcode.com/problems/delivering-boxes-from-storage-to-ports/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1687_DeliveringBoxesFromStorageToPortsTest {

    private final Solution1687_DeliveringBoxesFromStorageToPorts solution = new Solution1687_DeliveringBoxesFromStorageToPorts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  boxes = [[1,1],[2,1],[1,1]], portsCount = 2, maxBoxes = 3, maxWeight = 3
        // Output: 4
        int[][] boxes = new int[][]{{1, 1}, {2, 1}, {1, 1}};
        int portsCount = 2;
        int maxBoxes = 3;
        int maxWeight = 3;
        int expected = 4;

        int actual = solution.boxDelivering(boxes, portsCount, maxBoxes, maxWeight);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  boxes = [[1,2],[3,3],[3,1],[3,1],[2,4]], portsCount = 3, maxBoxes = 3, maxWeight = 6
        // Output: 6
        int[][] boxes = new int[][]{{1, 2}, {3, 3}, {3, 1}, {3, 1}, {2, 4}};
        int portsCount = 3;
        int maxBoxes = 3;
        int maxWeight = 6;
        int expected = 6;

        int actual = solution.boxDelivering(boxes, portsCount, maxBoxes, maxWeight);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  boxes = [[1,4],[1,2],[2,1],[2,1],[3,2],[3,4]], portsCount = 3, maxBoxes = 6, maxWeight = 7
        // Output: 6
        int[][] boxes = new int[][]{{1, 4}, {1, 2}, {2, 1}, {2, 1}, {3, 2}, {3, 4}};
        int portsCount = 3;
        int maxBoxes = 6;
        int maxWeight = 7;
        int expected = 6;

        int actual = solution.boxDelivering(boxes, portsCount, maxBoxes, maxWeight);

        assertEquals(expected, actual);
    }
}
