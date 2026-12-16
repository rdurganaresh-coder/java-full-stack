package leetcode.math_bits.lc_2607_make_k_subarray_sums_equal.java;

// Problem: Make K-Subarray Sums Equal
// Approach 1/2: Easy to understand | DSU + Median | Group Connected Indices | O(n log n) | Java
// Source: https://leetcode.com/problems/make-k-subarray-sums-equal/

import java.util.*;

class DSU{
    List<Integer> par=new ArrayList<>();
    List<Integer> size=new ArrayList<>();

    DSU(int n){
        for(int i=0;i<n;i++){
            par.add(i);
            size.add(1);
        }
    }
    int findUlp(int node){
        if(par.get(node)==node) return node;
        int ulp=findUlp(par.get(node));
        par.set(node,ulp);
        return par.get(node);
    }
    void unionBySize(int u,int v){
        int ulp_u=findUlp(u);
        int ulp_v=findUlp(v);
        if(ulp_u==ulp_v) return;
        else if(size.get(ulp_u)<size.get(ulp_v)){
            size.set(ulp_v,size.get(ulp_u)+size.get(ulp_v));
            par.set(ulp_u,ulp_v);
        }
        else{
            size.set(ulp_u,size.get(ulp_u)+size.get(ulp_v));
            par.set(ulp_v,ulp_u);
        }
    }
}
/**
 * [PROBLEM STATEMENT]
 * #2607 - Make K-Subarray Sums Equal (Medium)
 *
 * You are given a 0-indexed integer array arr and an integer k. The array arr is circular. In other words,
 * the first element of the array is the next element of the last element, and the last element of the array
 * is the previous element of the first element.
 *
 * You can do the following operation any number of times:
 *
 * - Pick any element from arr and increase or decrease it by 1.
 *
 * Return the minimum number of operations such that the sum of each subarray of length k is equal.
 *
 * A subarray is a contiguous part of the array.
 *
 * Example 1:
 *
 * Input: arr = [1,4,1,3], k = 2
 * Output: 1
 * Explanation: we can do one operation on index 1 to make its value equal to 3.
 * The array after the operation is [1,3,1,3]
 * - Subarray starts at index 0 is [1, 3], and its sum is 4
 * - Subarray starts at index 1 is [3, 1], and its sum is 4
 * - Subarray starts at index 2 is [1, 3], and its sum is 4
 * - Subarray starts at index 3 is [3, 1], and its sum is 4
 *
 * Example 2:
 *
 * Input: arr = [2,5,5,7], k = 3
 * Output: 5
 * Explanation: we can do three operations on index 0 to make its value equal to 5 and two operations on
 * index 3 to make its value equal to 5.
 * The array after the operations is [5,5,5,5]
 * - Subarray starts at index 0 is [5, 5, 5], and its sum is 15
 * - Subarray starts at index 1 is [5, 5, 5], and its sum is 15
 * - Subarray starts at index 2 is [5, 5, 5], and its sum is 15
 * - Subarray starts at index 3 is [5, 5, 5], and its sum is 15
 *
 * Constraints:
 *
 * - 1 <= k <= arr.length <= 10^5
 *
 * - 1 <= arr[i] <= 10^9
 */
public class Solution2607_MakeKSubarraySumsEqual_Approach1 {
    public long makeSubKSumEqual(int[] arr, int k) {
        int n=arr.length;
        DSU ds=new DSU(n);
        for(int i=0;i<n;i++){
            int u=i,v=(i+k)%n;
            ds.unionBySize(u,v);
        }
        HashMap<Integer,List<Integer>> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            int ulp=ds.findUlp(i);
            List<Integer> li=mp.get(ulp);
            mp.computeIfAbsent(ulp, x -> new ArrayList<>()).add(arr[i]);
        }
        long ans=0;
        for(Map.Entry<Integer,List<Integer>> e: mp.entrySet()){
            List<Integer> values=e.getValue();
            Collections.sort(values);
            int size=values.size();
            int mid=values.get(size/2);
            long cost=0;
            for(int i=0;i<size;i++){
                cost+=Math.abs(values.get(i)-mid);
            }
            ans+=cost;
        }
        return ans;
    }
}
