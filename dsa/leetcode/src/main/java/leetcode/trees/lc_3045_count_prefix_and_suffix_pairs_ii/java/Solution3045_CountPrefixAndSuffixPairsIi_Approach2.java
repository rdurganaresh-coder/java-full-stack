package leetcode.trees.lc_3045_count_prefix_and_suffix_pairs_ii.java;

// Problem: Count Prefix and Suffix Pairs II
// Approach 2/2: [Java] Trie, use two chars as key
// Source: https://leetcode.com/problems/count-prefix-and-suffix-pairs-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3045 - Count Prefix and Suffix Pairs II (Hard)
 *
 * You are given a 0-indexed string array words.
 *
 * Let's define a boolean function isPrefixAndSuffix that takes two strings, str1 and str2:
 *
 * - isPrefixAndSuffix(str1, str2) returns true if str1 is both a prefix and a suffix of str2, and false
 * otherwise.
 *
 * For example, isPrefixAndSuffix("aba", "ababa") is true because "aba" is a prefix of "ababa" and also a
 * suffix, but isPrefixAndSuffix("abc", "abcd") is false.
 *
 * Return an integer denoting the number of index pairs (i, j) such that i < j, and
 * isPrefixAndSuffix(words[i], words[j]) is true.
 *
 * Example 1:
 *
 * Input: words = ["a","aba","ababa","aa"]
 * Output: 4
 * Explanation: In this example, the counted index pairs are:
 * i = 0 and j = 1 because isPrefixAndSuffix("a", "aba") is true.
 * i = 0 and j = 2 because isPrefixAndSuffix("a", "ababa") is true.
 * i = 0 and j = 3 because isPrefixAndSuffix("a", "aa") is true.
 * i = 1 and j = 2 because isPrefixAndSuffix("aba", "ababa") is true.
 * Therefore, the answer is 4.
 *
 * Example 2:
 *
 * Input: words = ["pa","papa","ma","mama"]
 * Output: 2
 * Explanation: In this example, the counted index pairs are:
 * i = 0 and j = 1 because isPrefixAndSuffix("pa", "papa") is true.
 * i = 2 and j = 3 because isPrefixAndSuffix("ma", "mama") is true.
 * Therefore, the answer is 2.
 *
 * Example 3:
 *
 * Input: words = ["abab","ab"]
 * Output: 0
 * Explanation: In this example, the only valid index pair is i = 0 and j = 1, and isPrefixAndSuffix("abab",
 * "ab") is false.
 * Therefore, the answer is 0.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 10^5
 *
 * - 1 <= words[i].length <= 10^5
 *
 * - words[i] consists only of lowercase English letters.
 *
 * - The sum of the lengths of all words[i] does not exceed 5 * 10^5.
 */
public class Solution3045_CountPrefixAndSuffixPairsIi_Approach2{

public static long countPrefixSuffixPairs(String[] words){
	long pairCnt = 0;

	class TrieNode{
		public int cnt;
		public Map<Pair<Character, Character>, TrieNode> twoChToNext;
		public TrieNode(){
			this.cnt = 0;
			this.twoChToNext = new HashMap<>();
		}
	}

	var root = new TrieNode();
	for (int wordIdx = words.length - 1; wordIdx >= 0; wordIdx -= 1){
		String curWord = words[wordIdx];

		TrieNode cur = root;
		for (int i = 0; i < curWord.length(); i += 1){
			var leftRightCh = new Pair<>(curWord.charAt(i),
				curWord.charAt(curWord.length() - 1 - i));
			if (!cur.twoChToNext.containsKey(leftRightCh)){
				cur.twoChToNext.put(leftRightCh, new TrieNode());
			}
			cur = cur.twoChToNext.get(leftRightCh);
			cur.cnt += 1;
		}

		pairCnt += cur.cnt - 1;
	}

	return pairCnt;
}

}
