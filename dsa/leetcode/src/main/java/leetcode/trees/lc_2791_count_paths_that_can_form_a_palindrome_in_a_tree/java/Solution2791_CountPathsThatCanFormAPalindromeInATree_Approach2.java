package leetcode.trees.lc_2791_count_paths_that_can_form_a_palindrome_in_a_tree.java;

// Problem: Count Paths That Can Form a Palindrome in a Tree
// Approach 2/2: Find palindrome using bit masking and DFS
// Source: https://leetcode.com/problems/count-paths-that-can-form-a-palindrome-in-a-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2791 - Count Paths That Can Form a Palindrome in a Tree (Hard)
 *
 * You are given a tree (i.e. a connected, undirected graph that has no cycles) rooted at node 0 consisting
 * of n nodes numbered from 0 to n - 1. The tree is represented by a 0-indexed array parent of size n, where
 * parent[i] is the parent of node i. Since node 0 is the root, parent[0] == -1.
 *
 * You are also given a string s of length n, where s[i] is the character assigned to the edge between i and
 * parent[i]. s[0] can be ignored.
 *
 * Return the number of pairs of nodes (u, v) such that u < v and the characters assigned to edges on the
 * path from u to v can be rearranged to form a palindrome.
 *
 * A string is a palindrome when it reads the same backwards as forwards.
 *
 * Example 1:
 *
 * Input: parent = [-1,0,0,1,1,2], s = "acaabc"
 * Output: 8
 * Explanation: The valid pairs are:
 * - All the pairs (0,1), (0,2), (1,3), (1,4) and (2,5) result in one character which is always a palindrome.
 * - The pair (2,3) result in the string "aca" which is a palindrome.
 * - The pair (1,5) result in the string "cac" which is a palindrome.
 * - The pair (3,5) result in the string "acac" which can be rearranged into the palindrome "acca".
 *
 * Example 2:
 *
 * Input: parent = [-1,0,0,0,0], s = "aaaaa"
 * Output: 10
 * Explanation: Any pair of nodes (u,v) where u < v is valid.
 *
 * Constraints:
 *
 * - n == parent.length == s.length
 *
 * - 1 <= n <= 10^5
 *
 * - 0 <= parent[i] <= n - 1 for all i >= 1
 *
 * - parent[0] == -1
 *
 * - parent represents a valid tree.
 *
 * - s consists of only lowercase English letters.
 */
public class Solution2791_CountPathsThatCanFormAPalindromeInATree_Approach2 {
    public long countPalindromePaths(List<Integer> parent, String s) {
        /*
        1. we find the mask from the root to the node.
        2. to find the data between the nodes, we check if this mask existed before, 
        if yes, that makes it a plaindrome to exist between the 
        last mask from the last node and this node
        3. One more check will be to flip one bit and check if that mask existed before,
        if yes, that means we found a palindrome with odd length
        4. We maintain the list if last seen masks, and we maintain the mask!
        5. we maintain the value for the complete count of plaindrome while looping 
        over the nodes
        */
        
        List<List<Integer>> graph = createAdjList(parent);
        Map<Integer, Long> previousMaskCountMap = new HashMap<>();
        return dfs(graph, 0, 0, previousMaskCountMap, s);        
    }

    private List<List<Integer>> createAdjList(List<Integer> parent) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<parent.size();i++) {
            graph.add(new ArrayList<>());
        }
        for(int i=1;i<parent.size();i++) {
            graph.get(parent.get(i)).add(i);
        }
        return graph;
    }

    private long dfs(List<List<Integer>> graph, int i, int mask, 
        Map<Integer, Long> previousMaskCountMap, String s) {
        long r=0;

        // Update the mask on this path for this character at position i
         mask = mask ^ 1 << (s.charAt(i)-'a');
        // increament the count of palindrome fromed with this node with the 
        // previous node found
        if(previousMaskCountMap.containsKey(mask)) {
            r += previousMaskCountMap.get(mask);
        }

        // we update the number for mask
        previousMaskCountMap.put(mask, r+1);
        
        // Move the 1 to the 25th position, and loop to find the match by flipping one bit
        for(int currMask=1<<25; currMask > 0;currMask >>= 1) {
            if(previousMaskCountMap.containsKey(mask ^ currMask)) {
                r += previousMaskCountMap.get(mask ^ currMask);
            }
        }

        List<Integer> neighbours = graph.get(i);
        for(Integer neighbour: neighbours) {
            r += dfs(graph, neighbour, mask, previousMaskCountMap, s);
        }
        return r;
    }
}
