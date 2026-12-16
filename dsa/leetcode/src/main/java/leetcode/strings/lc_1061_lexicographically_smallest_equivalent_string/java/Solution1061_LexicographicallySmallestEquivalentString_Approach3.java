package leetcode.strings.lc_1061_lexicographically_smallest_equivalent_string.java;

// Problem: Lexicographically Smallest Equivalent String
// Approach 3/3: Beats 100% with BFS & DFS Clean Approach || Very Easy Explained + illustration + video
// Source: https://leetcode.com/problems/lexicographically-smallest-equivalent-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1061 - Lexicographically Smallest Equivalent String (Medium)
 *
 * You are given two strings of the same length s1 and s2 and a string baseStr.
 *
 * We say s1[i] and s2[i] are equivalent characters.
 *
 * - For example, if s1 = "abc" and s2 = "cde", then we have 'a' == 'c', 'b' == 'd', and 'c' == 'e'.
 *
 * Equivalent characters follow the usual rules of any equivalence relation:
 *
 * - Reflexivity: 'a' == 'a'.
 *
 * - Symmetry: 'a' == 'b' implies 'b' == 'a'.
 *
 * - Transitivity: 'a' == 'b' and 'b' == 'c' implies 'a' == 'c'.
 *
 * For example, given the equivalency information from s1 = "abc" and s2 = "cde", "acd" and "aab" are
 * equivalent strings of baseStr = "eed", and "aab" is the lexicographically smallest equivalent string of
 * baseStr.
 *
 * Return the lexicographically smallest equivalent string of baseStr by using the equivalency information
 * from s1 and s2.
 *
 * Example 1:
 *
 * Input: s1 = "parker", s2 = "morris", baseStr = "parser"
 * Output: "makkek"
 * Explanation: Based on the equivalency information in s1 and s2, we can group their characters as [m,p],
 * [a,o], [k,r,s], [e,i].
 * The characters in each group are equivalent and sorted in lexicographical order.
 * So the answer is "makkek".
 *
 * Example 2:
 *
 * Input: s1 = "hello", s2 = "world", baseStr = "hold"
 * Output: "hdld"
 * Explanation: Based on the equivalency information in s1 and s2, we can group their characters as [h,w],
 * [d,e,o], [l,r].
 * So only the second letter 'o' in baseStr is changed to 'd', the answer is "hdld".
 *
 * Example 3:
 *
 * Input: s1 = "leetcode", s2 = "programs", baseStr = "sourcecode"
 * Output: "aauaaaaada"
 * Explanation: We group the equivalent characters in s1 and s2 as [a,o,e,r,s,c], [l,p], [g,t] and [d,m],
 * thus all letters in baseStr except 'u' and 'd' are transformed to 'a', the answer is "aauaaaaada".
 *
 * Constraints:
 *
 * - 1 <= s1.length, s2.length, baseStr <= 1000
 *
 * - s1.length == s2.length
 *
 * - s1, s2, and baseStr consist of lowercase English letters.
 */
public class Solution1061_LexicographicallySmallestEquivalentString_Approach3 {
    public void dfs(int node, List<List<Integer>> adj, boolean[] visited, List<Integer> group) {
        visited[node] = true;
        group.add(node);
        for (int nei : adj.get(node)) {
            if (!visited[nei]) {
                dfs(nei, adj, visited, group);
            }
        }
    }

    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 26; i++) adj.add(new ArrayList<>());

        // Step 1: Build graph
        for (int i = 0; i < s1.length(); i++) {
            int u = s1.charAt(i) - 'a';
            int v = s2.charAt(i) - 'a';
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[26];
        char[] rep = new char[26];

        // Step 2: Find connected components
        for (int i = 0; i < 26; i++) {
            if (!visited[i]) {
                List<Integer> group = new ArrayList<>();
                dfs(i, adj, visited, group);

                char minChar = 'z';
                for (int idx : group) {
                    minChar = (char)Math.min(minChar, (char)(idx + 'a'));
                }

                for (int idx : group) {
                    rep[idx] = minChar;
                }
            }
        }

        // Step 3: Build result
        StringBuilder res = new StringBuilder();
        for (char ch : baseStr.toCharArray()) {
            res.append(rep[ch - 'a'] == 0 ? ch : rep[ch - 'a']);
        }

        return res.toString();
    }
}
