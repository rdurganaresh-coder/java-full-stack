package leetcode.dp.lc_0118_pascal_s_triangle.java;

// Problem: Pascal's Triangle
// Approach 1/2: Simple Bottom-Up Approach | Example Walkthrough | 🔥 Beats 100% | C++ | Py | Java
// Source: https://leetcode.com/problems/pascals-triangle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #118 - Pascal's Triangle (Easy)
 *
 * You are given an integer numRows.
 *
 * Return the first numRows of Pascal's triangle.
 *
 * In Pascal's triangle, each number is the sum of the two numbers directly above it and the first and last
 * number on each row must be equal to 1, as shown below:
 *
 * Example 1:
 *
 * Input: numRows = 5
 * Output: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
 *
 * Example 2:
 *
 * Input: numRows = 1
 * Output: [[1]]
 *
 * Constraints:
 *
 * - 1 <= numRows <= 30
 */
public class Solution0118_PascalSTriangle_Approach1 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> pascal = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>(Collections.nCopies(i + 1, 1));
            
            for (int j = 1; j < i; j++) {
                int val = pascal.get(i - 1).get(j - 1) + pascal.get(i - 1).get(j);
                row.set(j, val);
            }
            pascal.add(row);
        }
        return pascal;
    }
}
