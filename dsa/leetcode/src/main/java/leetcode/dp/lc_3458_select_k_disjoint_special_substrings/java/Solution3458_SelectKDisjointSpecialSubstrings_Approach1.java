package leetcode.dp.lc_3458_select_k_disjoint_special_substrings.java;

// Problem: Select K Disjoint Special Substrings
// Approach 1/3: 🔥 Beats 100% 🔥 | 🌟 Proof 🌟 | ✔️ O(N * Log(N)) ✔️ | Hashing + Greedy | 2 Solution
// Source: https://leetcode.com/problems/select-k-disjoint-special-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3458 - Select K Disjoint Special Substrings (Medium)
 *
 * Given a string s of length n and an integer k, determine whether it is possible to select k disjoint
 * special substrings.
 *
 * A special substring is a substring where:
 *
 * - Any character present inside the substring should not appear outside it in the string.
 *
 * - The substring is not the entire string s.
 *
 * Note that all k substrings must be disjoint, meaning they cannot overlap.
 *
 * Return true if it is possible to select k such disjoint special substrings; otherwise, return false.
 *
 * Example 1:
 *
 * Input: s = "abcdbaefab", k = 2
 *
 * Output: true
 *
 * Explanation:
 *
 * - We can select two disjoint special substrings: "cd" and "ef".
 *
 * - "cd" contains the characters 'c' and 'd', which do not appear elsewhere in s.
 *
 * - "ef" contains the characters 'e' and 'f', which do not appear elsewhere in s.
 *
 * Example 2:
 *
 * Input: s = "cdefdc", k = 3
 *
 * Output: false
 *
 * Explanation:
 *
 * There can be at most 2 disjoint special substrings: "e" and "f". Since k = 3, the output is false.
 *
 * Example 3:
 *
 * Input: s = "abeabe", k = 0
 *
 * Output: true
 *
 * Constraints:
 *
 * - 2 <= n == s.length <= 5 * 10^4
 *
 * - 0 <= k <= 26
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3458_SelectKDisjointSpecialSubstrings_Approach1
{
    public boolean maxSubstringLength(String s, int k)
    {
        int strLen = s.length();
        if (k == 0)
        {
            return true;
        } 
            

        int[] firstOccur = new int[26];
        int[] lastOccur = new int[26];

        Arrays.fill(firstOccur, strLen);
        Arrays.fill(lastOccur, -1);

        // Step 1: Find first and last occurrence of each character
        for (int pos = 0; pos < strLen; pos++)
        {
            int charIdx = s.charAt(pos) - 'a';
            firstOccur[charIdx] = Math.min(firstOccur[charIdx], pos);
            lastOccur[charIdx] = Math.max(lastOccur[charIdx], pos);
        }

        List<int[]> segments = new ArrayList<>();

        // Step 2: Find valid segments
        for (int start = 0; start < strLen; start++)
        {
            if (start != firstOccur[s.charAt(start) - 'a'])
            {
                continue;
            } 

            int farthest = lastOccur[s.charAt(start) - 'a'];
            int current = start;
            boolean isValid = true;

            while (current <= farthest)
            {
                if (firstOccur[s.charAt(current) - 'a'] < start)
                {
                    isValid = false;
                    break;
                }
                
                farthest = Math.max(farthest, lastOccur[s.charAt(current) - 'a']);
                current++;
            }

            if (isValid && !(start == 0 && farthest == strLen - 1))
            {
                segments.add(new int[]{start, farthest});
            }
        }

        // Step 3: Sort the segments based on ending index
        segments.sort(Comparator.comparingInt(pair -> pair[1]));

        // Step 4: Count non-overlapping segments
        int segmentCount = 0, lastIndex = -1;
        for (int[] bounds : segments)
        {
            if (bounds[0] > lastIndex)
            {
                segmentCount++;
                lastIndex = bounds[1];
            }
        }

        return segmentCount >= k;
    }
}
