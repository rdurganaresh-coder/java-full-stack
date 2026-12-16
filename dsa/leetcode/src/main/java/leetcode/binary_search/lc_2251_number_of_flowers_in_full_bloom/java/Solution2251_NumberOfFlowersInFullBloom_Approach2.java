package leetcode.binary_search.lc_2251_number_of_flowers_in_full_bloom.java;

// Problem: Number of Flowers in Full Bloom
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/number-of-flowers-in-full-bloom/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2251 - Number of Flowers in Full Bloom (Hard)
 *
 * You are given a 0-indexed 2D integer array flowers, where flowers[i] = [start_i, end_i] means the i^th
 * flower will be in full bloom from start_i to end_i (inclusive). You are also given a 0-indexed integer
 * array people of size n, where people[i] is the time that the i^th person will arrive to see the flowers.
 *
 * Return an integer array answer of size n, where answer[i] is the number of flowers that are in full bloom
 * when the i^th person arrives.
 *
 * Example 1:
 *
 * Input: flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11]
 * Output: [1,2,2,2]
 * Explanation: The figure above shows the times when the flowers are in full bloom and when the people arrive.
 * For each person, we return the number of flowers in full bloom during their arrival.
 *
 * Example 2:
 *
 * Input: flowers = [[1,10],[3,3]], people = [3,3,2]
 * Output: [2,2,1]
 * Explanation: The figure above shows the times when the flowers are in full bloom and when the people arrive.
 * For each person, we return the number of flowers in full bloom during their arrival.
 *
 * Constraints:
 *
 * - 1 <= flowers.length <= 5 * 10^4
 *
 * - flowers[i].length == 2
 *
 * - 1 <= start_i <= end_i <= 10^9
 *
 * - 1 <= people.length <= 5 * 10^4
 *
 * - 1 <= people[i] <= 10^9
 */
public class Solution2251_NumberOfFlowersInFullBloom_Approach2 {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {
        TreeMap<Integer, Integer> difference = new TreeMap<>();
        difference.put(0, 0);
        
        for (int[] flower : flowers) {
            int start = flower[0];
            int end = flower[1] + 1;
            
            difference.put(start, difference.getOrDefault(start, 0) + 1);
            difference.put(end, difference.getOrDefault(end, 0) - 1);
        }
        
        List<Integer> positions = new ArrayList();
        List<Integer> prefix = new ArrayList();
        int curr = 0;
        
        for (int key : difference.keySet()) {
            positions.add(key);
            curr += difference.get(key);
            prefix.add(curr);
        }
        
        int[] ans = new int[people.length];
        for (int j = 0; j < people.length; j++) {
            int i = binarySearch(positions, people[j]) - 1;
            ans[j] = prefix.get(i);
        }
        
        return ans;
    }
    
    public int binarySearch(List<Integer> arr, int target) {
        int left = 0;
        int right = arr.size();
        while (left < right) {
            int mid = (left + right) / 2;
            if (target < arr.get(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
}
