package leetcode.dp.lc_0466_count_the_repetitions.java;

// Problem: Count The Repetitions
// Approach 2/2: Java Solution :)
// Source: https://leetcode.com/problems/count-the-repetitions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #466 - Count The Repetitions (Hard)
 *
 * We define str = [s, n] as the string str which consists of the string s concatenated n times.
 *
 * - For example, str == ["abc", 3] =="abcabcabc".
 *
 * We define that string s1 can be obtained from string s2 if we can remove some characters from s2 such
 * that it becomes s1.
 *
 * - For example, s1 = "abc" can be obtained from s2 = "abdbec" based on our definition by removing the
 * bolded underlined characters.
 *
 * You are given two strings s1 and s2 and two integers n1 and n2. You have the two strings str1 = [s1, n1]
 * and str2 = [s2, n2].
 *
 * Return the maximum integer m such that str = [str2, m] can be obtained from str1.
 *
 * Example 1:
 *
 * Input: s1 = "acb", n1 = 4, s2 = "ab", n2 = 2
 * Output: 2
 *
 * Example 2:
 *
 * Input: s1 = "acb", n1 = 1, s2 = "acb", n2 = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= s1.length, s2.length <= 100
 *
 * - s1 and s2 consist of lowercase English letters.
 *
 * - 1 <= n1, n2 <= 10^6
 */
public class Solution0466_CountTheRepetitions_Approach2 {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        int l1 = s1.length(), l2 = s2.length();
        int[] nxt = new int[l2+1], cnt = new int[l2+1];
        int count = 0, p = 0;
        for(int i=0;i<n1;i++){
            for(int j=0;j<l1;j++){
                if(s1.charAt(j)==s2.charAt(p)){
                    p++;
                }
                if(p==l2){
                    count++;
                    p=0;
                }
            }
            cnt[i] = count;
            nxt[i] = p;
            for(int j=0;j<i;j++){
                if(nxt[j]==p){
                    int prevCnt = cnt[j];
                    int patternCnt = (cnt[i]-cnt[j])*((n1-j-1)/(i-j));
                    int remainCnt = cnt[j+(n1-j-1)%(i-j)]-cnt[j];
                    return (prevCnt+patternCnt+remainCnt)/n2;
                }
            }
        }
        return cnt[n1-1]/n2;
    }
}
