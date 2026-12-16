package leetcode.matrix.lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings.java;

// Problem: Count Cells in Overlapping Horizontal and Vertical Substrings
// Approach 3/3: Z-Algorithm
// Source: https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3529 - Count Cells in Overlapping Horizontal and Vertical Substrings (Medium)
 *
 * You are given an m x n matrix grid consisting of characters and a string pattern.
 *
 * A horizontal substring is a contiguous sequence of characters read from left to right. If the end of a
 * row is reached before the substring is complete, it wraps to the first column of the next row and
 * continues as needed. You do not wrap from the bottom row back to the top.
 *
 * A vertical substring is a contiguous sequence of characters read from top to bottom. If the bottom of a
 * column is reached before the substring is complete, it wraps to the first row of the next column and
 * continues as needed. You do not wrap from the last column back to the first.
 *
 * Count the number of cells in the matrix that satisfy the following condition:
 *
 * - The cell must be part of at least one horizontal substring and at least one vertical substring, where
 * both substrings are equal to the given pattern.
 *
 * Return the count of these cells.
 *
 * Example 1:
 *
 * Input: grid =
 * [["a","a","c","c"],["b","b","b","c"],["a","a","b","a"],["c","a","a","c"],["a","a","b","a"]], pattern =
 * "abaca"
 *
 * Output: 1
 *
 * Explanation:
 *
 * The pattern "abaca" appears once as a horizontal substring (colored blue) and once as a vertical
 * substring (colored red), intersecting at one cell (colored purple).
 *
 * Example 2:
 *
 * Input: grid = [["c","a","a","a"],["a","a","b","a"],["b","b","a","a"],["a","a","b","a"]], pattern = "aba"
 *
 * Output: 4
 *
 * Explanation:
 *
 * The cells colored above are all part of at least one horizontal and one vertical substring matching the
 * pattern "aba".
 *
 * Example 3:
 *
 * Input: grid = [["a"]], pattern = "a"
 *
 * Output: 1
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 1000
 *
 * - 1 <= m * n <= 10^5
 *
 * - 1 <= pattern.length <= m * n
 *
 * - grid and pattern consist of only lowercase English letters.
 */
public class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3{
    // Z-Algorithm
    public int[] getIndices(String S , String P){
        String ZS = P + "#" + S;
        int N = ZS.length();

        int[] Z = new int[N];
        for(int i = 1 , L = 0 , R = 0 ; i < N ; i++){
            if(i < R) Z[i] = Math.min(R - i , Z[i - L]);
            while(i + Z[i] < N && ZS.charAt(Z[i]) == ZS.charAt(i + Z[i])) Z[i]++;
            if(i + Z[i] > R) R = i + (Z[L = i]);
        }

        ArrayList<Integer> indicesList = new ArrayList<>();
        for(int i = 0 ; i < Z.length ; i++){
            if(Z[i] == P.length()){
                indicesList.add(i - P.length() - 1);
            }
        }

        int[] indices = new int[indicesList.size()];
        for(int i = 0 ; i < indices.length ; i++){
            indices[i] = indicesList.get(i);
        }
        return indices;
    }

    public int countCells(char[][] A , String P){
        int N = A.length , M = A[0].length;
        
        // flatten horizontally and vertically by wrapping
        StringBuilder H = new StringBuilder() , V = new StringBuilder();
        for(int i = 0 ; i < N ; i++) for(int j = 0 ; j < M ; j++) H.append(A[i][j]);
        for(int j = 0 ; j < M ; j++) for(int i = 0 ; i < N ; i++) V.append(A[i][j]);
        
        // get Indices where the pattern matches;
        int[] H_indices = getIndices(H.toString() , P);
        int[] V_indices = getIndices(V.toString() , P);

        // use difference arrays to mark the cells optimally
        int[] H_mark = new int[N * M + 2];
        int[] V_mark = new int[N * M + 2];

        // marking horizontal ranges
        for(int index : H_indices){
            H_mark[index] += 1;
            H_mark[index + P.length()] -= 1;
        }
        
        // marking vertical ranges
        for(int index : V_indices){
            V_mark[index] += 1;
            V_mark[index + P.length()] -= 1;
        }
        
        // marking all the cells in horizontal and vertical ranges
        for(int i = 1 ; i < N * M ; i++){
            H_mark[i] += H_mark[i - 1];
            V_mark[i] += V_mark[i - 1];
        }
        
        int goodCells = 0;

        // count cells covered by both
        for(int i = 0 ; i < N ; i++){
            for(int j = 0 ; j < M ; j++){
                int Count_H_mark = H_mark[i * M + j];
                int Count_V_mark = V_mark[j * N + i];
                if(Count_H_mark > 0 && Count_V_mark > 0){
                    goodCells++;
                }
            }
        }
        
        return goodCells;
    }
}
