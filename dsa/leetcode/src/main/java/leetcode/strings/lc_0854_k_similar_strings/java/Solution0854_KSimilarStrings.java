package leetcode.strings.lc_0854_k_similar_strings.java;

// Problem: K-Similar Strings
// Approach 1/1: Very Easy To Understand the Solution ^^
// Source: https://leetcode.com/problems/k-similar-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #854 - K-Similar Strings (Hard)
 *
 * Strings s1 and s2 are k-similar (for some non-negative integer k) if we can swap the positions of two
 * letters in s1 exactly k times so that the resulting string equals s2.
 *
 * Given two anagrams s1 and s2, return the smallest k for which s1 and s2 are k-similar.
 *
 * Example 1:
 *
 * Input: s1 = "ab", s2 = "ba"
 * Output: 1
 * Explanation: The two string are 1-similar because we can use one swap to change s1 to s2: "ab" --> "ba".
 *
 * Example 2:
 *
 * Input: s1 = "abc", s2 = "bca"
 * Output: 2
 * Explanation: The two strings are 2-similar because we can use two swaps to change s1 to s2: "abc" -->
 * "bac" --> "bca".
 *
 * Constraints:
 *
 * - 1 <= s1.length <= 20
 *
 * - s2.length == s1.length
 *
 * - s1 and s2 contain only lowercase letters from the set {'a', 'b', 'c', 'd', 'e', 'f'}.
 *
 * - s2 is an anagram of s1.
 */
public class Solution0854_KSimilarStrings {
    public int kSimilarity(String s1, String s2) 
    {
        Queue<String> queue = new LinkedList<>();
        Set<String> set = new HashSet<>();

        queue.add(s1);
        set.add(s1);

        int count = 0;

        while(!queue.isEmpty())
        {
            int size = queue.size();
            while(size-- > 0)
            {
                String curr = queue.poll();
                if(curr.equals(s2))
                {
                    return count;
                }
                int i = 0;
                while(curr.charAt(i) == s2.charAt(i))
                {
                    i++;
                }
                for(int j = i+1; j<curr.length(); j++)
                {
                    if(curr.charAt(j) == s2.charAt(i) && curr.charAt(j) != s2.charAt(j))
                    {
                        String str = helper(curr , i , j);
                        if(!set.contains(str))
                        {
                            set.add(str);
                            queue.add(str);
                        }
                    }
                }
            }
            count++;
        }
        return count;
    }
    public String helper(String str , int i , int j)
    {
        char arr[] = str.toCharArray();
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        return new String(arr);
    }
}
