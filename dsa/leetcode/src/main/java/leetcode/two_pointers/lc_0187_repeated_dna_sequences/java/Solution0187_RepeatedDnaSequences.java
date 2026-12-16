package leetcode.two_pointers.lc_0187_repeated_dna_sequences.java;

// Problem: Repeated DNA Sequences
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/repeated-dna-sequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #187 - Repeated DNA Sequences (Medium)
 *
 * The DNA sequence is composed of a series of nucleotides abbreviated as 'A', 'C', 'G', and 'T'.
 *
 * - For example, "ACGAATTCCG" is a DNA sequence.
 *
 * When studying DNA, it is useful to identify repeated sequences within the DNA.
 *
 * Given a string s that represents a DNA sequence, return all the 10-letter-long sequences (substrings)
 * that occur more than once in a DNA molecule. You may return the answer in any order.
 *
 * Example 1:
 *
 * Input: s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
 * Output: ["AAAAACCCCC","CCCCCAAAAA"]
 *
 * Example 2:
 *
 * Input: s = "AAAAAAAAAAAAA"
 * Output: ["AAAAAAAAAA"]
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is either 'A', 'C', 'G', or 'T'.
 */
public class Solution0187_RepeatedDnaSequences {

    public List<String> findRepeatedDnaSequences(String s) {
        HashSet<String> set = new HashSet<>();
        int start = 0;
        HashSet<String> ans = new HashSet<>();
        for (int end = 10; end <= s.length(); end++) {
            if (set.contains(s.substring(start, end))) ans.add(
                s.substring(start, end)
            );
            set.add(s.substring(start, end));
            start++;
        }
        List<String> list = new ArrayList<>(ans);
        return list;
    }
}
