package leetcode.binary_search.lc_3008_find_beautiful_indices_in_the_given_array_ii.java;

// Problem: Find Beautiful Indices in the Given Array II
// Approach 3/3: Rabin Karp in Java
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
public class Solution3008_FindBeautifulIndicesInTheGivenArrayIi_Approach3 {
    int A = 31, B = (int)1e9+9;
    public List<Integer> beautifulIndices(String s, String a, String b, int k) {
        if(a.length()>s.length() || b.length()>s.length())return new ArrayList<>();

        int n = s.length();
        int[] hpref = new int[n+1];
        long[] pow = new long[n];
        pow[0] = 1;
        for(int i=1;i<n;i++)pow[i] = (pow[i-1]*A)%B;
        for(int i=0;i<n;i++)hpref[i+1] = (int)((hpref[i] + (s.charAt(i)-'a'+1l)*pow[i])%B);
        
        long hashA = 0, hashB = 0;
        for(int i=0;i<a.length();i++)hashA = (int)((hashA + (a.charAt(i)-'a'+1l)*pow[i])%B);
        for(int i=0;i<b.length();i++)hashB = (int)((hashB + (b.charAt(i)-'a'+1l)*pow[i])%B);
        List<Integer> indxA = new ArrayList<>();helper(hpref, pow, hashA, indxA, a.length());
        List<Integer> indxB = new ArrayList<>();helper(hpref, pow, hashB, indxB, b.length());
        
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
    private void helper(int[] hpref, long[] pow, long hpat, List<Integer> save, int len){
        for(int i=0;i+len<hpref.length;i++){
            long hash = (hpref[i+len] + B - hpref[i]) % B;
            if(hash == (hpat*pow[i])%B)save.add(i);
        }
    }
}
