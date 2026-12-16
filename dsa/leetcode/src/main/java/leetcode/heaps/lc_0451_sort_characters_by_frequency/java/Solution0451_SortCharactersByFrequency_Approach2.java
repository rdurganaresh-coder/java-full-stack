package leetcode.heaps.lc_0451_sort_characters_by_frequency.java;

// Problem: Sort Characters By Frequency
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/sort-characters-by-frequency/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #451 - Sort Characters By Frequency (Medium)
 *
 * Given a string s, sort it in decreasing order based on the frequency of the characters. The frequency of
 * a character is the number of times it appears in the string.
 *
 * Return the sorted string. If there are multiple answers, return any of them.
 *
 * Example 1:
 *
 * Input: s = "tree"
 * Output: "eert"
 * Explanation: 'e' appears twice while 'r' and 't' both appear once.
 * So 'e' must appear before both 'r' and 't'. Therefore "eetr" is also a valid answer.
 *
 * Example 2:
 *
 * Input: s = "cccaaa"
 * Output: "aaaccc"
 * Explanation: Both 'c' and 'a' appear three times, so both "cccaaa" and "aaaccc" are valid answers.
 * Note that "cacaca" is incorrect, as the same characters must be together.
 *
 * Example 3:
 *
 * Input: s = "Aabb"
 * Output: "bbAa"
 * Explanation: "bbaA" is also a valid answer, but "Aabb" is incorrect.
 * Note that 'A' and 'a' are treated as two different characters.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^5
 *
 * - s consists of uppercase and lowercase English letters and digits.
 */
public class Solution0451_SortCharactersByFrequency_Approach2 {
    public String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for(char c: s.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        PriorityQueue<pair> q = new PriorityQueue<>((a, b) -> b.f - a.f);
        for(char c: map.keySet())
            q.add(new pair(c, map.get(c)));
        
        StringBuilder res = new StringBuilder();
        while(!q.isEmpty()){
            pair r = q.poll();
            int f = r.f;
            while(f > 0){
                res.append(r.c);
                f--;
            }
        }   
        return res.toString();    
    }
}
class pair{
    char c;
    int f;
    
    public pair(char c, int f){
        this.c = c;
        this.f = f;
    }
}
