package leetcode.strings.lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions.java;

// Problem: Change Minimum Characters to Satisfy One of Three Conditions
// Approach 1/2: Easy Approach and Easy to Understand (Beat 100%) 😊😊
// Source: https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1737 - Change Minimum Characters to Satisfy One of Three Conditions (Medium)
 *
 * You are given two strings a and b that consist of lowercase letters. In one operation, you can change any
 * character in a or b to any lowercase letter.
 *
 * Your goal is to satisfy one of the following three conditions:
 *
 * - Every letter in a is strictly less than every letter in b in the alphabet.
 *
 * - Every letter in b is strictly less than every letter in a in the alphabet.
 *
 * - Both a and b consist of only one distinct letter.
 *
 * Return the minimum number of operations needed to achieve your goal.
 *
 * Example 1:
 *
 * Input: a = "aba", b = "caa"
 * Output: 2
 * Explanation: Consider the best way to make each condition true:
 * 1) Change b to "ccc" in 2 operations, then every letter in a is less than every letter in b.
 * 2) Change a to "bbb" and b to "aaa" in 3 operations, then every letter in b is less than every letter in a.
 * 3) Change a to "aaa" and b to "aaa" in 2 operations, then a and b consist of one distinct letter.
 * The best way was done in 2 operations (either condition 1 or condition 3).
 *
 * Example 2:
 *
 * Input: a = "dabadd", b = "cda"
 * Output: 3
 * Explanation: The best way is to make condition 1 true by changing b to "eee".
 *
 * Constraints:
 *
 * - 1 <= a.length, b.length <= 10^5
 *
 * - a and b consist only of lowercase letters.
 */
public class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach1 {
    public int minCharacters(String a, String b) {
        int lenA = a.length();
        int lenB = b.length();

        int[] freA = new int[26];
        for(char c : a.toCharArray()) freA[c - 'a']++;

        int[] freB = new int[26];
        for(char c : b.toCharArray()) freB[c - 'a']++;

        int maxA = 0;
        int maxB = 0;
        for(int i = 0;i < 26;i++){
            maxA = Math.max(maxA, freA[i]);
            maxB = Math.max(maxB, freB[i]);
        }
        for(int i = 1;i < 26;i++){
            freA[i] += freA[i-1];
            freB[i] += freB[i-1];
        }

        int ch = Integer.MAX_VALUE;
        for(int i = 0;i < 26;i++){
            if(i == 0){
                int val1 = freA[i];
                int val2 = freB[25];
                ch = Math.min(ch, val1+val2);
                
                val1 = freA[25];
                val2 = freB[i];
                ch = Math.min(ch, val1+val2);
            }
            else{
                int val1 = freA[i-1];
                int val2 = freB[25]-freB[i-1];
                ch = Math.min(ch, val1+val2);
                
                val1 = freA[25]-freA[i-1];
                val2 = freB[i-1];
                ch = Math.min(ch, val1+val2);
            }
            
        }
        
        int val = (lenA-maxA) + (lenB-maxB);
        return Math.min(val, ch);
    }
}
