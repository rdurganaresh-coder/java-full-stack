package leetcode.dp.lc_2060_check_if_an_original_string_exists_given_two_encoded_strings.java;

// Problem: Check if an Original String Exists Given Two Encoded Strings
// Approach 2/3: Check if an original string exists given two edcoded strings
// Source: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2060 - Check if an Original String Exists Given Two Encoded Strings (Hard)
 *
 * An original string, consisting of lowercase English letters, can be encoded by the following steps:
 *
 * - Arbitrarily split it into a sequence of some number of non-empty substrings.
 *
 * - Arbitrarily choose some elements (possibly none) of the sequence, and replace each with its length (as
 * a numeric string).
 *
 * - Concatenate the sequence as the encoded string.
 *
 * For example, one way to encode an original string "abcdefghijklmnop" might be:
 *
 * - Split it as a sequence: ["ab", "cdefghijklmn", "o", "p"].
 *
 * - Choose the second and third elements to be replaced by their lengths, respectively. The sequence
 * becomes ["ab", "12", "1", "p"].
 *
 * - Concatenate the elements of the sequence to get the encoded string: "ab121p".
 *
 * Given two encoded strings s1 and s2, consisting of lowercase English letters and digits 1-9 (inclusive),
 * return true if there exists an original string that could be encoded as both s1 and s2. Otherwise, return
 * false.
 *
 * Note: The test cases are generated such that the number of consecutive digits in s1 and s2 does not exceed 3.
 *
 * Example 1:
 *
 * Input: s1 = "internationalization", s2 = "i18n"
 * Output: true
 * Explanation: It is possible that "internationalization" was the original string.
 * - "internationalization"
 *   -> Split:       ["internationalization"]
 *   -> Do not replace any element
 *   -> Concatenate:  "internationalization", which is s1.
 * - "internationalization"
 *   -> Split:       ["i", "nternationalizatio", "n"]
 *   -> Replace:     ["i", "18",                 "n"]
 *   -> Concatenate:  "i18n", which is s2
 *
 * Example 2:
 *
 * Input: s1 = "l123e", s2 = "44"
 * Output: true
 * Explanation: It is possible that "leetcode" was the original string.
 * - "leetcode"
 *   -> Split:      ["l", "e", "et", "cod", "e"]
 *   -> Replace:    ["l", "1", "2",  "3",   "e"]
 *   -> Concatenate: "l123e", which is s1.
 * - "leetcode"
 *   -> Split:      ["leet", "code"]
 *   -> Replace:    ["4",    "4"]
 *   -> Concatenate: "44", which is s2.
 *
 * Example 3:
 *
 * Input: s1 = "a5b", s2 = "c5b"
 * Output: false
 * Explanation: It is impossible.
 * - The original string encoded as s1 must start with the letter 'a'.
 * - The original string encoded as s2 must start with the letter 'c'.
 *
 * Constraints:
 *
 * - 1 <= s1.length, s2.length <= 40
 *
 * - s1 and s2 consist of digits 1-9 (inclusive), and lowercase English letters only.
 *
 * - The number of consecutive digits in s1 and s2 does not exceed 3.
 */
public class Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2 {
    private boolean[][][] visited;
    private char[] s1, s2;
    
    public boolean possiblyEquals(String s1Str, String s2Str) {
        this.s1 = s1Str.toCharArray();
        this.s2 = s2Str.toCharArray();
        
        // diff ranges strictly between [-999, 999]. 
        // Adding 1000 guarantees a non-negative index up to 2000.
        visited = new boolean[s1.length + 1][s2.length + 1][2001];
        
        return dfs(0, 0, 0);
    }
    
    private boolean dfs(int i, int j, int diff) {
        // Base condition: both strings are fully processed and perfectly aligned
        if (i == s1.length && j == s2.length) {
            return diff == 0;
        }
        
        // If this state has already been evaluated and failed, skip
        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;
        
        // Case 1: Process numeric wildcard characters in s1
        if (i < s1.length && Character.isDigit(s1[i])) {
            int val = 0;
            // Parse up to 3 consecutive digits
            for (int k = i; k < Math.min(i + 3, s1.length) && Character.isDigit(s1[k]); k++) {
                val = val * 10 + (s1[k] - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return true;
                }
            }
        } 
        // Case 2: Process numeric wildcard characters in s2
        else if (j < s2.length && Character.isDigit(s2[j])) {
            int val = 0;
            for (int k = j; k < Math.min(j + 3, s2.length) && Character.isDigit(s2[k]); k++) {
                val = val * 10 + (s2[k] - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return true;
                }
            }
        } 
        // Case 3: Process literal character matching
        else {
            // s1 is artificially longer, consume an s2 character wildcard
            if (diff > 0 && j < s2.length && Character.isLetter(s2[j])) {
                if (dfs(i, j + 1, diff - 1)) return true;
            } 
            // s2 is artificially longer, consume an s1 character wildcard
            else if (diff < 0 && i < s1.length && Character.isLetter(s1[i])) {
                if (dfs(i + 1, j, diff + 1)) return true;
            } 
            // Both are strictly aligned, literal characters must match perfectly
            else if (diff == 0 && i < s1.length && j < s2.length && s1[i] == s2[j]) {
                if (dfs(i + 1, j + 1, 0)) return true;
            }
        }
        
        return false;
    }
}
