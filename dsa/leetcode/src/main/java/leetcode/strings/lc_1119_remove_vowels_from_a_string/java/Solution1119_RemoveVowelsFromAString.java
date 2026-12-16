package leetcode.strings.lc_1119_remove_vowels_from_a_string.java;

// Problem: Remove Vowels from a String
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/remove-vowels-from-a-string/

import java.util.*;

public class Solution1119_RemoveVowelsFromAString {
    private boolean isVowel(char c) {
        return c == 'a' || c == 'i' || c == 'e' || c == 'o' || c == 'u';
    }
    
    public String removeVowels(String s) {
        StringBuffer ans = new StringBuffer(s.length());
        
        for (int i = 0; i < s.length(); i++) {
            if (!isVowel(s.charAt(i))) {
                ans.append(s.charAt(i));
            }
        }
        
        return ans.toString();
    }
}
