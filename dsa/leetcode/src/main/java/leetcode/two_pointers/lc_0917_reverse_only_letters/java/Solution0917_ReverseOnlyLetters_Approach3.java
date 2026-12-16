package leetcode.two_pointers.lc_0917_reverse_only_letters.java;

// Problem: Reverse Only Letters
// Approach 3/3: Two Pointers | Reverse Only Letters | O(n) Time
// Source: https://leetcode.com/problems/reverse-only-letters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #917 - Reverse Only Letters (Easy)
 *
 * Given a string s, reverse the string according to the following rules:
 *
 * - All the characters that are not English letters remain in the same position.
 *
 * - All the English letters (lowercase or uppercase) should be reversed.
 *
 * Return s after reversing it.
 *
 * Example 1:
 *
 * Input: s = "ab-cd"
 * Output: "dc-ba"
 *
 * Example 2:
 *
 * Input: s = "a-bC-dEf-ghIj"
 * Output: "j-Ih-gfE-dCba"
 *
 * Example 3:
 *
 * Input: s = "Test1ng-Leet=code-Q!"
 * Output: "Qedo1ct-eeLg=ntse-T!"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s consists of characters with ASCII values in the range [33, 122].
 *
 * - s does not contain '\"' or '\\'.
 */
public class Solution0917_ReverseOnlyLetters_Approach3 {
    public String reverseOnlyLetters(String s) {
        int i=0;
        int j=s.length()-1;
        char[] c=s.toCharArray();
        while(i<j){
            if(!Character.isLetter(c[i])){
                i++;
                continue;
            }
            if(!Character.isLetter(c[j])){
                j--;
                continue;
            }
            char t=c[i];
            c[i]=c[j];
            c[j]=t;
            i++;
            j--;
        }
        return new String(c);
    }
}
