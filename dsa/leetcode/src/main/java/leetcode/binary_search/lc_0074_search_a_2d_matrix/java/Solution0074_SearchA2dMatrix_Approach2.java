package leetcode.binary_search.lc_0074_search_a_2d_matrix.java;

// Problem: Search a 2D Matrix
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/search-a-2d-matrix/

import java.util.*;

//Similar to binary search in 1D array, here the search space is from (0,0) to (m-1,n-1)
/**
 * [PROBLEM STATEMENT]
 * #74 - Search a 2D Matrix (Medium)
 *
 * You are given an m x n integer matrix matrix with the following two properties:
 *
 * - Each row is sorted in non-decreasing order.
 *
 * - The first integer of each row is greater than the last integer of the previous row.
 *
 * Given an integer target, return true if target is in matrix or false otherwise.
 *
 * You must write a solution in O(log(m * n)) time complexity.
 *
 * Example 1:
 *
 * Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
 * Output: true
 *
 * Example 2:
 *
 * Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
 * Output: false
 *
 * Constraints:
 *
 * - m == matrix.length
 *
 * - n == matrix[i].length
 *
 * - 1 <= m, n <= 100
 *
 * - -10^4 <= matrix[i][j], target <= 10^4
 */
public class Solution0074_SearchA2dMatrix_Approach2 {

    public boolean searchMatrix(int[][] matrix, int target) {
        int i = 0, j = matrix[0].length - 1;
        while (i < matrix.length && j >= 0) {
            if (matrix[i][j] == target) {
		 return true;
	    } else if (matrix[i][j] > target) {
		 j--;
	    } else {
		 i++;
	    }
        }
        return false;
    }

    //    Time: O(log(mn)) | Space: O(1)
    public boolean searchMatrix2(int[][] matrix, int target) {
        if(matrix.length == 0) return false;

        int rows = matrix.length;
        int columns = matrix[0].length;

        int low = 0;
        int high = rows * columns;

        while(low < high) {
            int mid = (low+high)/2;

            if(matrix[mid/columns][mid%columns] == target) {
                return true;
            } else if (matrix[mid/columns][mid%columns] < target) {
                low = mid+1;
            } else {
                high = mid;
            }
        }
        return false;
    }
}
