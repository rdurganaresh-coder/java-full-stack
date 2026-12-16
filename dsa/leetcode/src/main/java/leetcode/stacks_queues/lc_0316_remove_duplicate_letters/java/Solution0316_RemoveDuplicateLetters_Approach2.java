package leetcode.stacks_queues.lc_0316_remove_duplicate_letters.java;

// Problem: Remove Duplicate Letters
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/remove-duplicate-letters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #316 - Remove Duplicate Letters (Medium)
 *
 * Given a string s, remove duplicate letters so that every letter appears once and only once. The relative
 * order of the letters that were not removed must be preserved. You must make sure your result is the
 * smallest in lexicographical order among all possible results.
 *
 * Example 1:
 *
 * Input: s = "bcabc"
 * Output: "abc"
 *
 * Example 2:
 *
 * Input: s = "cbacdcbc"
 * Output: "acdb"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of lowercase English letters.
 *
 * Note: This question is the same as 1081: https://leetcode.com/problems/smallest-subsequence-of-distinct-
 * characters/
 */
public class Solution0316_RemoveDuplicateLetters_Approach2 {
    public String removeDuplicateLetters(String s) {
        Set<Character> seen = new HashSet<>();
        HashMap<Character, Integer> last = new HashMap<>();
        for(char c : s.toCharArray()){
            if(!last.containsKey(c))
                last.put(c, s.lastIndexOf(c));
        }
        Stack<Character> stack = new Stack();
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(seen.contains(c))
                continue;
            while(!stack.isEmpty() && stack.peek() > c && i < last.get(stack.peek()))
                seen.remove(stack.pop());
            stack.push(c);
            seen.add(c);        
        }
        StringBuilder sb = new StringBuilder();
        for(char c: stack)
            sb.append(c);
        return sb.toString();            
    }
}
