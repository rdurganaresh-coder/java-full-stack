package leetcode.arrays.lc_1722_minimize_hamming_distance_after_swap_operations.java;

// Problem: Minimize Hamming Distance After Swap Operations
// Approach 3/3: solved using DSU | video solution available
// Source: https://leetcode.com/problems/minimize-hamming-distance-after-swap-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1722 - Minimize Hamming Distance After Swap Operations (Medium)
 *
 * You are given two integer arrays, source and target, both of length n. You are also given an array
 * allowedSwaps where each allowedSwaps[i] = [a_i, b_i] indicates that you are allowed to swap the elements
 * at index a_i and index b_i (0-indexed) of array source. Note that you can swap elements at a specific
 * pair of indices multiple times and in any order.
 *
 * The Hamming distance of two arrays of the same length, source and target, is the number of positions
 * where the elements are different. Formally, it is the number of indices i for 0 <= i <= n-1 where
 * source[i] != target[i] (0-indexed).
 *
 * Return the minimum Hamming distance of source and target after performing any amount of swap operations
 * on array source.
 *
 * Example 1:
 *
 * Input: source = [1,2,3,4], target = [2,1,4,5], allowedSwaps = [[0,1],[2,3]]
 * Output: 1
 * Explanation: source can be transformed the following way:
 * - Swap indices 0 and 1: source = [2,1,3,4]
 * - Swap indices 2 and 3: source = [2,1,4,3]
 * The Hamming distance of source and target is 1 as they differ in 1 position: index 3.
 *
 * Example 2:
 *
 * Input: source = [1,2,3,4], target = [1,3,2,4], allowedSwaps = []
 * Output: 2
 * Explanation: There are no allowed swaps.
 * The Hamming distance of source and target is 2 as they differ in 2 positions: index 1 and index 2.
 *
 * Example 3:
 *
 * Input: source = [5,1,2,4,3], target = [1,5,4,2,3], allowedSwaps = [[0,4],[4,2],[1,3],[1,4]]
 * Output: 0
 *
 * Constraints:
 *
 * - n == source.length == target.length
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= source[i], target[i] <= 10^5
 *
 * - 0 <= allowedSwaps.length <= 10^5
 *
 * - allowedSwaps[i].length == 2
 *
 * - 0 <= a_i, b_i <= n - 1
 *
 * - a_i != b_i
 */
public class Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3 {

    int[] parent, rank;

    int find(int x){
        if(parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    void unite(int a, int b){
        a = find(a);
        b = find(b);
        if(a == b) return;

        if(rank[a] < rank[b]){
            int temp = a;
            a = b;
            b = temp;
        }

        parent[b] = a;
        if(rank[a] == rank[b]) rank[a]++;
    }

    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        int n = source.length;

        parent = new int[n];
        rank = new int[n];

        for(int i=0;i<n;i++) parent[i] = i;

        for(int[] e : allowedSwaps){
            unite(e[0], e[1]);
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();

        for(int i=0;i<n;i++){
            int root = find(i);
            groups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        int ans = 0;

        for(List<Integer> idxs : groups.values()){
            Map<Integer,Integer> freq = new HashMap<>();

            for(int i : idxs)
                freq.put(source[i], freq.getOrDefault(source[i],0)+1);

            for(int i : idxs){
                if(freq.getOrDefault(target[i],0) > 0){
                    freq.put(target[i], freq.get(target[i]) - 1);
                }else{
                    ans++;
                }
            }
        }

        return ans;
    }
}
