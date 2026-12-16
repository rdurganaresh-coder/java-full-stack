package leetcode.two_pointers.lc_0408_valid_word_abbreviation.java;

// Problem: Valid Word Abbreviation
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/valid-word-abbreviation/

import java.util.*;

public class Solution0408_ValidWordAbbreviation {
    public boolean validWordAbbreviation(String word, String abbr) {
        int i = 0, j = 0;
        while (i < word.length() && j < abbr.length()) {
            if (word.charAt(i) == abbr.charAt(j)) {
                i++;
                j++;
                continue;
            }
            if (abbr.charAt(j) <= '0' || abbr.charAt(j) > '9')
                return false;
            int num = 0;
            while (j < abbr.length() && Character.isDigit(abbr.charAt(j))) {
                num = num * 10 + abbr.charAt(j) - '0';
                j++;
            }
            i += num;
        }
        return i == word.length() && j == abbr.length();
    }
}
