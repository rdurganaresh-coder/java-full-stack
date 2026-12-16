package leetcode.strings.lc_2047_number_of_valid_words_in_a_sentence.java;

// Problem: Number of Valid Words in a Sentence
// Approach 1/1: Java 📝 || Beats 100% ⚡|| 3-Checks🧠
// Source: https://leetcode.com/problems/number-of-valid-words-in-a-sentence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2047 - Number of Valid Words in a Sentence (Easy)
 *
 * A sentence consists of lowercase letters ('a' to 'z'), digits ('0' to '9'), hyphens ('-'), punctuation
 * marks ('!', '.', and ','), and spaces (' ') only. Each sentence can be broken down into one or more
 * tokens separated by one or more spaces ' '.
 *
 * A token is a valid word if all three of the following are true:
 *
 * - It only contains lowercase letters, hyphens, and/or punctuation (no digits).
 *
 * - There is at most one hyphen '-'. If present, it must be surrounded by lowercase characters ("a-b" is
 * valid, but "-ab" and "ab-" are not valid).
 *
 * - There is at most one punctuation mark. If present, it must be at the end of the token ("ab,", "cd!",
 * and "." are valid, but "a!b" and "c.," are not valid).
 *
 * Examples of valid words include "a-b.", "afad", "ba-c", "a!", and "!".
 *
 * Given a string sentence, return the number of valid words in sentence.
 *
 * Example 1:
 *
 * Input: sentence = "cat and  dog"
 * Output: 3
 * Explanation: The valid words in the sentence are "cat", "and", and "dog".
 *
 * Example 2:
 *
 * Input: sentence = "!this  1-s b8d!"
 * Output: 0
 * Explanation: There are no valid words in the sentence.
 * "!this" is invalid because it starts with a punctuation mark.
 * "1-s" and "b8d" are invalid because they contain digits.
 *
 * Example 3:
 *
 * Input: sentence = "alice and  bob are playing stone-game10"
 * Output: 5
 * Explanation: The valid words in the sentence are "alice", "and", "bob", "are", and "playing".
 * "stone-game10" is invalid because it contains digits.
 *
 * Constraints:
 *
 * - 1 <= sentence.length <= 1000
 *
 * - sentence only contains lowercase English letters, digits, ' ', '-', '!', '.', and ','.
 *
 * - There will be at least 1 token.
 */
public class Solution2047_NumberOfValidWordsInASentence {
    public int countValidWords(String sentence) {
      String []words=sentence.trim().split("\\s+");
        int count=0;
        for(String word:words){
            if(hyphenCheck(word)&&digitCheck(word)&&puchuationCheck(word))count++;
        }
        return count;
    }
    public static boolean hyphenCheck(String s){
        int hypenCount=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='-'){
                hypenCount++;
                if(hypenCount>1)return false;
                if(i==0||i==s.length()-1)return false;
                // this given me to much BT
                if(!Character.isLowerCase(s.charAt(i-1))||!Character.isLowerCase(s.charAt(i+1)))return false;
            }
        }
        return true;
    }
    public static boolean digitCheck(String s){
        for(char c:s.toCharArray())if(c>='0'&& c<='9')return false;
        return true;
    }
    public static boolean puchuationCheck(String s){
//        int index=s.length()-1;
//        int i=0;
//        for(char c:s.toCharArray()){
//            if(i!=index&&(c=='.'||c=='!'))return false;
//            i++;
//        }
        //don't check last one
        for(int i=0;i<s.length()-1;i++)if(s.charAt(i)=='.'||s.charAt(i)=='!'||s.charAt(i)==',')return false;
        return true;
    }

}
