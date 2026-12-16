package leetcode.trees.lc_2452_words_within_two_edits_of_dictionary.java;

// Problem: Words Within Two Edits of Dictionary
// Approach 3/3: ⚡️Solution of the Day || 🎯95.46% Beats || ✅ Step by Step Explanation
// Source: https://leetcode.com/problems/words-within-two-edits-of-dictionary/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2452 - Words Within Two Edits of Dictionary (Medium)
 *
 * You are given two string arrays, queries and dictionary. All words in each array comprise of lowercase
 * English letters and have the same length.
 *
 * In one edit you can take a word from queries, and change any letter in it to any other letter. Find all
 * words from queries that, after a maximum of two edits, equal some word from dictionary.
 *
 * Return a list of all words from queries, that match with some word from dictionary after a maximum of two
 * edits. Return the words in the same order they appear in queries.
 *
 * Example 1:
 *
 * Input: queries = ["word","note","ants","wood"], dictionary = ["wood","joke","moat"]
 * Output: ["word","note","wood"]
 * Explanation:
 * - Changing the 'r' in "word" to 'o' allows it to equal the dictionary word "wood".
 * - Changing the 'n' to 'j' and the 't' to 'k' in "note" changes it to "joke".
 * - It would take more than 2 edits for "ants" to equal a dictionary word.
 * - "wood" can remain unchanged (0 edits) and match the corresponding dictionary word.
 * Thus, we return ["word","note","wood"].
 *
 * Example 2:
 *
 * Input: queries = ["yes"], dictionary = ["not"]
 * Output: []
 * Explanation:
 * Applying any two edits to "yes" cannot make it equal to "not". Thus, we return an empty array.
 *
 * Constraints:
 *
 * - 1 <= queries.length, dictionary.length <= 100
 *
 * - n == queries[i].length == dictionary[j].length
 *
 * - 1 <= n <= 100
 *
 * - All queries[i] and dictionary[j] are composed of lowercase English letters.
 */
public class Solution2452_WordsWithinTwoEditsOfDictionary_Approach3 {
    boolean hasMatch(String query, String[] dictionary) {
        boolean found = false;
        for (String dict : dictionary) {
            int diffMax = 2;
            for (int i=0;i<dict.length();i++) {
                if (dict.charAt(i) != query.charAt(i)) {
                    diffMax--;
                }
                if (diffMax < 0) {
                    break;
                }
            }
            if (diffMax >= 0) {
                return true;
            }
        }

        return found;
    }

    public List<String> twoEditWords(String[] queries, String[] dictionary) {

        List<String> result = new ArrayList<>();
        for (String query : queries) {
            if (hasMatch(query, dictionary)) {
                result.add(query);
            }
        }

        return result;
    }
}
