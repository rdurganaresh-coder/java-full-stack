package leetcode.matrix.lc_1284_minimum_number_of_flips_to_convert_binary_matrix_to_zero_matri.java;

// Problem: Minimum Number of Flips to Convert Binary Matrix to Zero Matrix
// Approach 2/2: 23/4/26 - BFS
// Source: https://leetcode.com/problems/minimum-number-of-flips-to-convert-binary-matrix-to-zero-matrix/

import java.util.*;

// This code can be heavily optimized by modifying the Data class
// We can use int to store the states
// And modify the int value by thinking it as an array 
class Data{
    int arr[][];
    int steps;
    Data(int arr[][],int steps){
        int m = arr.length;
        int n = arr[0].length;

        this.arr = new int[m][n];

        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                this.arr[r][c] = arr[r][c];
            }
        }
        
        this.steps = steps;
    }
}

/**
 * [PROBLEM STATEMENT]
 * #1284 - Minimum Number of Flips to Convert Binary Matrix to Zero Matrix (Hard)
 *
 * Given a m x n binary matrix mat. In one step, you can choose one cell and flip it and all the four
 * neighbors of it if they exist (Flip is changing 1 to 0 and 0 to 1). A pair of cells are called neighbors
 * if they share one edge.
 *
 * Return the minimum number of steps required to convert mat to a zero matrix or -1 if you cannot.
 *
 * A binary matrix is a matrix with all cells equal to 0 or 1 only.
 *
 * A zero matrix is a matrix with all cells equal to 0.
 *
 * Example 1:
 *
 * Input: mat = [[0,0],[0,1]]
 * Output: 3
 * Explanation: One possible solution is to flip (1, 0) then (0, 1) and finally (1, 1) as shown.
 *
 * Example 2:
 *
 * Input: mat = [[0]]
 * Output: 0
 * Explanation: Given matrix is a zero matrix. We do not need to change it.
 *
 * Example 3:
 *
 * Input: mat = [[1,0,0],[1,0,0]]
 * Output: -1
 * Explanation: Given matrix cannot be a zero matrix.
 *
 * Constraints:
 *
 * - m == mat.length
 *
 * - n == mat[i].length
 *
 * - 1 <= m, n <= 3
 *
 * - mat[i][j] is either 0 or 1.
 */
public class Solution1284_MinimumNumberOfFlipsToConvertBinaryMatrixToZeroMatrix_Approach2 {
    public int minFlips(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int len = m * n;

        PriorityQueue<Data> q = new PriorityQueue<>((a,b)->(a.steps-b.steps));
        Set<String> set = new HashSet<>();

        q.offer(new Data(mat,0));

        while(!q.isEmpty()){
            Data d = q.poll();
            int arr[][] = d.arr;
            int ct = 0;

            StringBuilder sb = new StringBuilder("");

            for(int r=0;r<m;r++){
                for(int c=0;c<n;c++){
                    sb.append(arr[r][c]);
                    if(arr[r][c] == 1)
                        ct++;
                }
            }

            if(ct == 0)
                return d.steps;

            String state = sb.toString();

            if(set.contains(state))
                continue;
            
            set.add(state);
            
            for(int r=0;r<m;r++){
                for(int c=0;c<n;c++){

                    int nxtDir[][] = new int[][]{{r+1,c+0},{r-1,c+0},{r+0,c+1},{r+0,c-1}};
                    
                    arr[r][c] ^= 1;
                    for(int i=0;i<4;i++){
                        int nR = nxtDir[i][0];
                        int nC = nxtDir[i][1];
                        if(nR >= 0 && nR < m && nC >= 0 && nC < n)
                            arr[nR][nC] ^= 1;
                    }

                    q.offer(new Data(arr,d.steps+1));

                    arr[r][c] ^= 1;
                    for(int i=0;i<4;i++){
                        int nR = nxtDir[i][0];
                        int nC = nxtDir[i][1];
                        if(nR >= 0 && nR < m && nC >= 0 && nC < n)
                            arr[nR][nC] ^= 1;
                    }

                }
            }

        }

        return -1;

    }
}
