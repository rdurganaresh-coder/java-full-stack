package leetcode.binary_search.lc_1739_building_boxes.java;

// Problem: Building Boxes
// Approach 2/2: Do You see the Pattern? (4 lines of code)
// Source: https://leetcode.com/problems/building-boxes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1739 - Building Boxes (Hard)
 *
 * You have a cubic storeroom where the width, length, and height of the room are all equal to n units. You
 * are asked to place n boxes in this room where each box is a cube of unit side length. There are however
 * some rules to placing the boxes:
 *
 * - You can place the boxes anywhere on the floor.
 *
 * - If box x is placed on top of the box y, then each side of the four vertical sides of the box y must
 * either be adjacent to another box or to a wall.
 *
 * Given an integer n, return the minimum possible number of boxes touching the floor.
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: 3
 * Explanation: The figure above is for the placement of the three boxes.
 * These boxes are placed in the corner of the room, where the corner is on the left side.
 *
 * Example 2:
 *
 * Input: n = 4
 * Output: 3
 * Explanation: The figure above is for the placement of the four boxes.
 * These boxes are placed in the corner of the room, where the corner is on the left side.
 *
 * Example 3:
 *
 * Input: n = 10
 * Output: 6
 * Explanation: The figure above is for the placement of the ten boxes.
 * These boxes are placed in the corner of the room, where the corner is on the back side.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 */
public class Solution1739_BuildingBoxes_Approach2 {
    public int minimumBoxes(int n) {
        int floor = 0;
        for (int i = 1, k = 0; i <= n; k++) {
            for (int j = 1; j <= k && i <= n; j++, floor++, i+=j-1) {
            }
        }
        return floor;
    }
}
