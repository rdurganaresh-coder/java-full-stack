package leetcode.strings.lc_0824_goat_latin.java;

// Problem: Goat Latin
// Approach 1/1: Beats 85%
// Source: https://leetcode.com/problems/goat-latin/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #824 - Goat Latin (Easy)
 *
 * You are given a string sentence that consist of words separated by spaces. Each word consists of
 * lowercase and uppercase letters only.
 *
 * We would like to convert the sentence to "Goat Latin" (a made-up language similar to Pig Latin.) The
 * rules of Goat Latin are as follows:
 *
 * - If a word begins with a vowel ('a', 'e', 'i', 'o', or 'u'), append "ma" to the end of the word.
 *
 * - For example, the word "apple" becomes "applema".
 *
 * - If a word begins with a consonant (i.e., not a vowel), remove the first letter and append it to the
 * end, then add "ma".
 *
 * - For example, the word "goat" becomes "oatgma".
 *
 * - Add one letter 'a' to the end of each word per its word index in the sentence, starting with 1.
 *
 * - For example, the first word gets "a" added to the end, the second word gets "aa" added to the end, and
 * so on.
 *
 * Return the final sentence representing the conversion from sentence to Goat Latin.
 *
 * Example 1:
 *
 * Input: sentence = "I speak Goat Latin"
 * Output: "Imaa peaksmaaa oatGmaaaa atinLmaaaaa"
 *
 * Example 2:
 *
 * Input: sentence = "The quick brown fox jumped over the lazy dog"
 * Output: "heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa azylmaaaaaaaaa
 * ogdmaaaaaaaaaa"
 *
 * Constraints:
 *
 * - 1 <= sentence.length <= 150
 *
 * - sentence consists of English letters and spaces.
 *
 * - sentence has no leading or trailing spaces.
 *
 * - All the words in sentence are separated by a single space.
 */
public class Solution0824_GoatLatin {
    public String toGoatLatin(String sentence) 
    {
        int front = 0;
        int move = 0;
        int rear = sentence.length();

        int count = 1;

        StringBuilder result = new StringBuilder();

        while(front < rear)
        {
            while(move < rear && sentence.charAt(move) != ' ')
            {
                move++;
            }

            String word = sentence.substring(front , move);

            move = move + 1;
            front = move;

            StringBuilder sb = new StringBuilder(word);

            if(isVowel(sb.charAt(0)))
            {
                sb.append("ma");
            }
            else 
            {
                char ch = sb.charAt(0);
                sb.deleteCharAt(0);
                sb.append(ch);
                sb.append("ma");
            }

            
            for(int i=0;i<count;i++)
            {
                sb.append('a');
            }

            count++;

            result.append(sb);

            if(front < rear)
            {
                result.append(" ");
            }
        }

        return result.toString();
    }


    public boolean isVowel(char ch)
    {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
               ch == 'A'|| ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
    }
}
