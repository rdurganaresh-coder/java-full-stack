package leetcode.strings.lc_0984_string_without_aaa_or_bbb.java;

// Problem: String Without AAA or BBB
// Approach 2/3: Java using simple if-else conditions || Beats 100% ✅
// Source: https://leetcode.com/problems/string-without-aaa-or-bbb/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #984 - String Without AAA or BBB (Medium)
 *
 * Given two integers a and b, return any string s such that:
 *
 * - s has length a + b and contains exactly a 'a' letters, and exactly b 'b' letters,
 *
 * - The substring 'aaa' does not occur in s, and
 *
 * - The substring 'bbb' does not occur in s.
 *
 * Example 1:
 *
 * Input: a = 1, b = 2
 * Output: "abb"
 * Explanation: "abb", "bab" and "bba" are all correct answers.
 *
 * Example 2:
 *
 * Input: a = 4, b = 1
 * Output: "aabaa"
 *
 * Constraints:
 *
 * - 0 <= a, b <= 100
 *
 * - It is guaranteed such an s exists for the given a and b.
 */
public class Solution0984_StringWithoutAaaOrBbb_Approach2 {
    public String strWithout3a3b(int a, int b) {
        StringBuilder sb = new StringBuilder();
        while(a>0 || b>0){
            if(a>b){
                if(a>1){
                    sb.append("aa");
                    a-=2;
                }
                else{
                    sb.append("a");
                    a--;
                }
                if(b>0){
                    sb.append("b");
                    b--;
                }
            }
            else if(b>a){
                if(b>1){
                    sb.append("bb");
                    b-=2;
                }
                else{
                    sb.append("b");
                    b--;
                }
                if(a>0){
                    sb.append("a");
                    a--;
                }
            }
            else{
                sb.append("ab");
                a--;
                b--;
            }
        }
        return sb.toString();
    }
}
