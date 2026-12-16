package leetcode.binary_search.lc_3008_find_beautiful_indices_in_the_given_array_ii.java;

// Problem: Find Beautiful Indices in the Given Array II
// Approach 2/3: z function O(n) in java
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
public class Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach2 {
    int A = 29, B = (int)1e9+9;
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        if(a.length()>s.length() || b.length()>s.length())return new ArrayList<>();

        int n = s.length();
        int na = a.length(), nb = b.length();
        a = a + "#" + s;
        b = b + "#" + s;
        int[] z = new int[a.length()]; zfunc(a, z);
        int[] z1 = new int[b.length()]; zfunc(b, z1);

        List<Integer> indxA = new ArrayList<>();helper(z, indxA, na);
        List<Integer> indxB = new ArrayList<>();helper(z1, indxB, nb);
        
        List<Integer> out = new ArrayList<>();
        int j = 0;
        for (int i : indxA) {
            while (j < indxB.size() && indxB.get(j) < i - k) {
                j++;
            }
            if (j < indxB.size() && indxB.get(j) <= i + k) {
                out.add(i);
            }
        }
        return out;
    }
    private void zfunc(String s, int[] z){
        int l=0,r=0, n = z.length;
        for(int i=1;i<n;i++){
            z[i] = Math.max(0, Math.min(z[i-l], r-i));
            while(i+z[i]<n && s.charAt(z[i]) == s.charAt(i+z[i]))z[i]++;
            if(i+z[i]>r){
                l = i;
                r = i+z[i];
            }
        }
    }
    private void helper(int[] z, List<Integer> save, int len){
        for(int i=0;i+len+1<z.length;i++){
            if(z[i+len+1]==len)save.add(i);
        }
    }
}
