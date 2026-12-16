package leetcode.arrays.lc_1580_put_boxes_into_the_warehouse_ii.java;

// Problem: Put Boxes Into the Warehouse II
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/put-boxes-into-the-warehouse-ii/

import java.util.*;

public class Solution1580_PutBoxesIntoTheWarehouseIi_Approach2 {

    public int maxBoxesInWarehouse(int[] boxes, int[] warehouse) {
        int warehouseSize = warehouse.length;

        // Sort the boxes by height
        Arrays.sort(boxes);

        int leftIndex = 0;
        int rightIndex = warehouseSize - 1;
        int boxCount = 0;
        int boxIndex = boxes.length - 1;

        // Iterate through the boxes from largest to smallest
        while (leftIndex <= rightIndex && boxIndex >= 0) {
            // Check if the current box can fit in the leftmost available room
            if (boxes[boxIndex] <= warehouse[leftIndex]) {
                boxCount++;
                leftIndex++;
                // Check if the current box can fit in the rightmost available room
            } else if (boxes[boxIndex] <= warehouse[rightIndex]) {
                boxCount++;
                rightIndex--;
            }
            boxIndex--;
        }

        return boxCount;
    }
}
