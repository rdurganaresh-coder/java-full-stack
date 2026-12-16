package leetcode.strings.lc_1347_minimum_number_of_steps_to_make_two_strings_anagram.java;

// Problem: Minimum Number of Steps to Make Two Strings Anagram
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/

import java.util.*;

/*-------------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
--------------------------------*/  
/**
 * [PROBLEM STATEMENT]
 * #1347 - Minimum Number of Steps to Make Two Strings Anagram (Medium)
 *
 * You are given two strings of the same length s and t. In one step you can choose any character of t and
 * replace it with another character.
 *
 * Return the minimum number of steps to make t an anagram of s.
 *
 * An Anagram of a string is a string that contains the same characters with a different (or the same) ordering.
 *
 * Example 1:
 *
 * Input: s = "bab", t = "aba"
 * Output: 1
 * Explanation: Replace the first 'a' in t with b, t = "bba" which is anagram of s.
 *
 * Example 2:
 *
 * Input: s = "leetcode", t = "practice"
 * Output: 5
 * Explanation: Replace 'p', 'r', 'a', 'i' and 'c' from t with proper characters to make t anagram of s.
 *
 * Example 3:
 *
 * Input: s = "anagram", t = "mangaar"
 * Output: 0
 * Explanation: "anagram" and "mangaar" are anagrams.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^4
 *
 * - s.length == t.length
 *
 * - s and t consist of lowercase English letters only.
 */
public class Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach2 {
    public int minSteps(String s, String t) {
        Map<Character, Integer> map1 = new HashMap<>();
        for(char c: s.toCharArray())
            map1.put(c, map1.getOrDefault(c, 0) + 1);

        int res = 0;
        for(char c: t.toCharArray()){
            if(map1.containsKey(c) && map1.get(c) > 0){
                map1.put(c, map1.get(c)-1);
            }
            else{
                res++;
            }
        }    
        return res;
    }
}
