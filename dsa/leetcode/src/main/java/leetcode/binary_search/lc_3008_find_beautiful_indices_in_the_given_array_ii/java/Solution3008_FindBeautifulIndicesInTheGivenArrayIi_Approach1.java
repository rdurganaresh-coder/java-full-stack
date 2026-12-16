package leetcode.binary_search.lc_3008_find_beautiful_indices_in_the_given_array_ii.java;

// Problem: Find Beautiful Indices in the Given Array II
// Approach 1/3: Easy Kmp and BS solution
// Source: https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3008 - Find Beautiful Indices in the Given Array II (Hard)
 *
 * You are given a 0-indexed string s, a string a, a string b, and an integer k.
 *
 * An index i is beautiful if:
 *
 * - 0 <= i <= s.length - a.length
 *
 * - s[i..(i + a.length - 1)] == a
 *
 * - There exists an index j such that:
 *
 * - 0 <= j <= s.length - b.length
 *
 * - s[j..(j + b.length - 1)] == b
 *
 * - |j - i| <= k
 *
 * Return the array that contains beautiful indices in sorted order from smallest to largest.
 *
 * Example 1:
 *
 * Input: s = "isawsquirrelnearmysquirrelhouseohmy", a = "my", b = "squirrel", k = 15
 * Output: [16,33]
 * Explanation: There are 2 beautiful indices: [16,33].
 * - The index 16 is beautiful as s[16..17] == "my" and there exists an index 4 with s[4..11] == "squirrel"
 * and |16 - 4| <= 15.
 * - The index 33 is beautiful as s[33..34] == "my" and there exists an index 18 with s[18..25] ==
 * "squirrel" and |33 - 18| <= 15.
 * Thus we return [16,33] as the result.
 *
 * Example 2:
 *
 * Input: s = "abcd", a = "a", b = "a", k = 4
 * Output: [0]
 * Explanation: There is 1 beautiful index: [0].
 * - The index 0 is beautiful as s[0..0] == "a" and there exists an index 0 with s[0..0] == "a" and |0 - 0| <= 4.
 * Thus we return [0] as the result.
 *
 * Constraints:
 *
 * - 1 <= k <= s.length <= 5 * 10^5
 *
 * - 1 <= a.length, b.length <= 5 * 10^5
 *
 * - s, a, and b contain only lowercase English letters.
 */
public class Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach1 {
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        int[] lcsa = kmp(a);
        int[] lcsb = kmp(b);

        List<Integer> occa = findIndex(s,a,lcsa);
        List<Integer> occb = findIndex(s,b,lcsb);
        
        List<Integer> ans = new ArrayList<>();

        for(int it : occa){
            if(isPresent(occb, it-k, it+k)){
                ans.add(it);
            }
        }

        return ans;
    }

    private int[] kmp(String a){
        int[] lcs = new int[a.length()];

        for(int i = 1, j = 0;i < a.length();i++){
            while (j > 0 && a.charAt(i) != a.charAt(j)) {
                j = lcs[j - 1];
            }
            
            if (a.charAt(i) == a.charAt(j)) {
                j++;
            }
            
            lcs[i] = j;
        }

        return lcs;
    }

    private List<Integer> findIndex(String s, String a, int[] lcs){
        List<Integer> index = new ArrayList<>();

        for(int i = 0, j = 0;i < s.length();i++){
            while(j > 0 && s.charAt(i) != a.charAt(j)){
                j = lcs[j-1];
            }

            if(s.charAt(i) == a.charAt(j)){
                j++;
            }

            if(j == a.length()){
                index.add(i-j+1);
                j = lcs[j-1];
            }
        }

        return index;
    }

    private boolean isPresent(List<Integer> nums, int s, int e){
        int lo = 0, hi = nums.size()-1;

        while(lo <= hi){
            int mid = (lo + hi) / 2;

            if(nums.get(mid) < s){
                lo = mid + 1;
            }
            else if(nums.get(mid) > e){
                hi = mid - 1;
            }
            else{
                return true;
            }
        }

        return false;
    }
}
