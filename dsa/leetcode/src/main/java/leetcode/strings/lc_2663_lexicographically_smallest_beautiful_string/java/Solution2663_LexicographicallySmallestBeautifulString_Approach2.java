package leetcode.strings.lc_2663_lexicographically_smallest_beautiful_string.java;

// Problem: Lexicographically Smallest Beautiful String
// Approach 2/2: JAVA SOLUTION
// Source: https://leetcode.com/problems/lexicographically-smallest-beautiful-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2663 - Lexicographically Smallest Beautiful String (Hard)
 *
 * A string is beautiful if:
 *
 * - It consists of the first k letters of the English lowercase alphabet.
 *
 * - It does not contain any substring of length 2 or more which is a palindrome.
 *
 * You are given a beautiful string s of length n and a positive integer k.
 *
 * Return the lexicographically smallest string of length n, which is larger than s and is beautiful. If
 * there is no such string, return an empty string.
 *
 * A string a is lexicographically larger than a string b (of the same length) if in the first position
 * where a and b differ, a has a character strictly larger than the corresponding character in b.
 *
 * - For example, "abcd" is lexicographically larger than "abcc" because the first position they differ is
 * at the fourth character, and d is greater than c.
 *
 * Example 1:
 *
 * Input: s = "abcz", k = 26
 * Output: "abda"
 * Explanation: The string "abda" is beautiful and lexicographically larger than the string "abcz".
 * It can be proven that there is no string that is lexicographically larger than the string "abcz",
 * beautiful, and lexicographically smaller than the string "abda".
 *
 * Example 2:
 *
 * Input: s = "dc", k = 4
 * Output: ""
 * Explanation: It can be proven that there is no string that is lexicographically larger than the string
 * "dc" and is beautiful.
 *
 * Constraints:
 *
 * - 1 <= n == s.length <= 10^5
 *
 * - 4 <= k <= 26
 *
 * - s is a beautiful string.
 */
public class Solution2663_LexicographicallySmallestBeautifulString_Approach2 {
    private char getNextValidChar(char start, char end, Set<Character> invalids){
        char ch = start;
        while(ch <= end){
            if(!invalids.contains(ch)) return ch;
            ch++;
        }
        return '$';
    }

    public String smallestBeautifulString(String s, int k) {
        int n = s.length();
        int i = n-1;
        char arr[] = s.toCharArray();
        while(i>=0){
            Set<Character> invalids = new HashSet<>();
            if(i-2>=0) invalids.add(s.charAt(i-2));
            if(i-1>=0) invalids.add(s.charAt(i-1));
            char start = (char)(s.charAt(i)+1);
            char end = (char)('a'+k-1);
            char nextValidChar = getNextValidChar(start,end,invalids) ;
            if(nextValidChar != '$'){
                arr[i] = nextValidChar;
                for(int j = i+1;j<s.length();j++){
                    SortedSet<Character> set = new TreeSet<>(Arrays.asList('a','b','c'));
                    if(j-2>=0) set.remove(arr[j-2]);
                    if(j-1>=0) set.remove(arr[j-1]);
                    arr[j] = set.first();
                }
                return new String(arr);
            }
            i--;
        }  
        return "";
    }
}
