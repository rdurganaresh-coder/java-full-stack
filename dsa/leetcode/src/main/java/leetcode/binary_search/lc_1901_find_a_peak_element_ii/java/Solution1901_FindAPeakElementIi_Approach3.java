package leetcode.binary_search.lc_1901_find_a_peak_element_ii.java;

// Problem: Find a Peak Element II
// Approach 3/3: Binary Search Solution
// Source: https://leetcode.com/problems/find-a-peak-element-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1901 - Find a Peak Element II (Medium)
 *
 * A peak element in a 2D grid is an element that is strictly greater than all of its adjacent neighbors to
 * the left, right, top, and bottom.
 *
 * Given a 0-indexed m x n matrix mat where no two adjacent cells are equal, find any peak element mat[i][j]
 * and return the length 2 array [i,j].
 *
 * You may assume that the entire matrix is surrounded by an outer perimeter with the value -1 in each cell.
 *
 * You must write an algorithm that runs in O(m log(n)) or O(n log(m)) time.
 *
 * Example 1:
 *
 * Input: mat = [[1,4],[3,2]]
 * Output: [0,1]
 * Explanation: Both 3 and 4 are peak elements so [1,0] and [0,1] are both acceptable answers.
 *
 * Example 2:
 *
 * Input: mat = [[10,20,15],[21,30,14],[7,16,32]]
 * Output: [1,1]
 * Explanation: Both 30 and 32 are peak elements so [1,1] and [2,2] are both acceptable answers.
 *
 * Constraints:
 *
 * - m == mat.length
 *
 * - n == mat[i].length
 *
 * - 1 <= m, n <= 500
 *
 * - 1 <= mat[i][j] <= 10^5
 *
 * - No two adjacent cells are equal.
 */
public class Solution1901_FindAPeakElementIi_Approach3 
{
    public int findmax(int[][]mat,int mid)
    {
        int idx=0;
        int maxi=mat[0][mid];
        for(int i=1;i<mat.length;i++)
        {
            if(mat[i][mid]>maxi)
            {
                maxi=mat[i][mid];
                idx=i;
            }
        }
        return idx;
    }
    public int[] findPeakGrid(int[][] mat) 
    {
        int n=mat.length;
        int m=mat[0].length;
        int l=0;
        int r=m-1;
        while(l<=r)
        {
            int mid=l+(r-l)/2;
            int idx=findmax(mat,mid);
            int left=-1;
            int right=-1;
            if(mid-1>=0) left=mat[idx][mid-1];
            if(mid+1<m) right=mat[idx][mid+1];
            if(mat[idx][mid]>left&&mat[idx][mid]>right)
            {
                return new int[]{idx,mid};
            }
            else if(left>mat[idx][mid])
            {
                r=mid-1;
            }
            else
            {
                l=mid+1;
            }
        }
        return new int[]{-1,-1};
    }
//please upvote if you find helpful...
}
