package leetcode.dp.lc_3277_maximum_xor_score_subarray_queries.java;

// Problem: Maximum XOR Score Subarray Queries
// Approach 1/1: Prefix Maximum
// Source: https://leetcode.com/problems/maximum-xor-score-subarray-queries/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3277 - Maximum XOR Score Subarray Queries (Hard)
 *
 * You are given an array nums of n integers, and a 2D integer array queries of size q, where queries[i] =
 * [l_i, r_i].
 *
 * For each query, you must find the maximum XOR score of any subarray of nums[l_i..r_i].
 *
 * The XOR score of an array a is found by repeatedly applying the following operations on a so that only
 * one element remains, that is the score:
 *
 * - Simultaneously replace a[i] with a[i] XOR a[i + 1] for all indices i except the last one.
 *
 * - Remove the last element of a.
 *
 * Return an array answer of size q where answer[i] is the answer to query i.
 *
 * Example 1:
 *
 * Input: nums = [2,8,4,32,16,1], queries = [[0,2],[1,4],[0,5]]
 *
 * Output: [12,60,60]
 *
 * Explanation:
 *
 * In the first query, nums[0..2] has 6 subarrays [2], [8], [4], [2, 8], [8, 4], and [2, 8, 4] each with a
 * respective XOR score of 2, 8, 4, 10, 12, and 6. The answer for the query is 12, the largest of all XOR
 * scores.
 *
 * In the second query, the subarray of nums[1..4] with the largest XOR score is nums[1..4] with a score of 60.
 *
 * In the third query, the subarray of nums[0..5] with the largest XOR score is nums[1..4] with a score of 60.
 *
 * Example 2:
 *
 * Input: nums = [0,7,3,2,8,5,1], queries = [[0,3],[1,5],[2,4],[2,6],[5,6]]
 *
 * Output: [7,14,11,14,5]
 *
 * Explanation:
 *
 * Index |
 * nums[l_i..r_i] |
 * Maximum XOR Score Subarray |
 * Maximum Subarray XOR Score |
 *
 * 0 |
 * [0, 7, 3, 2] |
 * [7] |
 * 7 |
 *
 * 1 |
 * [7, 3, 2, 8, 5] |
 * [7, 3, 2, 8] |
 * 14 |
 *
 * 2 |
 * [3, 2, 8] |
 * [3, 2, 8] |
 * 11 |
 *
 * 3 |
 * [3, 2, 8, 5, 1] |
 * [2, 8, 5, 1] |
 * 14 |
 *
 * 4 |
 * [5, 1] |
 * [5] |
 * 5 |
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 2000
 *
 * - 0 <= nums[i] <= 2^31 - 1
 *
 * - 1 <= q == queries.length <= 10^5
 *
 * - queries[i].length == 2
 *
 * - queries[i] = [l_i, r_i]
 *
 * - 0 <= l_i <= r_i <= n - 1
 */
public class Solution3277_MaximumXorScoreSubarrayQueries {
    public int[] maximumSubarrayXor(int[] nums, int[][] query) {
        int n=nums.length;
        int matxor[][]=new int[n][];

        matxor[0]=new int[n];
        for(int i=0;i<n;i++){
            matxor[0][i]=nums[i];
        }
        // System.out.println("level=0"+Arrays.toString(matxor[0]));
        int colsize=n-1;
        for(int level=1;level<n;level++){
            matxor[level]=new int[colsize--];

            for(int j=0;j<=colsize;j++){
                matxor[level][j]=matxor[level-1][j]^matxor[level-1][j+1];
            }
            // System.out.println("level="+level+" "+Arrays.toString(matxor[level]));
        }

        updatePreMax(matxor);

        int qlen=query.length;
        int ans[]=new int[qlen];

        int st,end,xor;
        int idx,depth;
        for(int i=0;i<qlen;i++){
            st=query[i][0];
            end=query[i][1];
            xor=0;

            for(idx=st;idx<=end;idx++){
                /*
                for(int depth=0;depth<=end-idx;depth++){
                    xor=Math.max(xor,matxor[depth][idx]);
                }
                */
                depth=end-idx;
                xor=Math.max(xor,matxor[depth][idx]);
            }
            ans[i]=xor;
        }

        return ans;
    }
    public void updatePreMax(int matxor[][]){
        for(int idx=0;idx<matxor.length;idx++){
            for(int depth=1;depth<matxor.length-idx;depth++){
                matxor[depth][idx]=Math.max(matxor[depth-1][idx],matxor[depth][idx]);
            }
        }
    }
}
