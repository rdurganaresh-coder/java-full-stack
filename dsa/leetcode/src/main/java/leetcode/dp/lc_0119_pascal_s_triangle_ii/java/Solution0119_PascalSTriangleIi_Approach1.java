package leetcode.dp.lc_0119_pascal_s_triangle_ii.java;

// Problem: Pascal's Triangle II
// Approach 1/2: 【Video】Give me 10 minutes - How we think about a solution - Python JavaScript, Java, C++
// Source: https://leetcode.com/problems/pascals-triangle-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #119 - Pascal's Triangle II (Easy)
 *
 * Given an integer rowIndex, return the rowIndex^th (0-indexed) row of the Pascal's triangle.
 *
 * In Pascal's triangle, each number is the sum of the two numbers directly above it as shown:
 *
 * Example 1:
 *
 * Input: rowIndex = 3
 * Output: [1,3,3,1]
 *
 * Example 2:
 *
 * Input: rowIndex = 0
 * Output: [1]
 *
 * Example 3:
 *
 * Input: rowIndex = 1
 * Output: [1,1]
 *
 * Constraints:
 *
 * - 0 <= rowIndex <= 33
 *
 * Follow up: Could you optimize your algorithm to use only O(rowIndex) extra space?
 */
public class Solution0119_PascalSTriangleIi_Approach1 {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1);

        for (int i = 0; i < rowIndex; i++) {
            List<Integer> newRow = new ArrayList<>();
            newRow.add(1);
            for (int j = 1; j < row.size(); j++) {
                newRow.add(row.get(j - 1) + row.get(j));
            }
            newRow.add(1);
            row = newRow;
        }

        return row;        
    }
}
