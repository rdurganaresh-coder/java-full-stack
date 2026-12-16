package leetcode.strings.lc_3527_find_the_most_common_response.java;

// Problem: Find the Most Common Response
// Approach 2/3: HashMap 
// Source: https://leetcode.com/problems/find-the-most-common-response/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3527 - Find the Most Common Response (Medium)
 *
 * You are given a 2D string array responses where each responses[i] is an array of strings representing
 * survey responses from the i^th day.
 *
 * Return the most common response across all days after removing duplicate responses within each
 * responses[i]. If there is a tie, return the lexicographically smallest response.
 *
 * Example 1:
 *
 * Input: responses = [["good","ok","good","ok"],["ok","bad","good","ok","ok"],["good"],["bad"]]
 *
 * Output: "good"
 *
 * Explanation:
 *
 * - After removing duplicates within each list, responses = [["good", "ok"], ["ok", "bad", "good"],
 * ["good"], ["bad"]].
 *
 * - "good" appears 3 times, "ok" appears 2 times, and "bad" appears 2 times.
 *
 * - Return "good" because it has the highest frequency.
 *
 * Example 2:
 *
 * Input: responses = [["good","ok","good"],["ok","bad"],["bad","notsure"],["great","good"]]
 *
 * Output: "bad"
 *
 * Explanation:
 *
 * - After removing duplicates within each list we have responses = [["good", "ok"], ["ok", "bad"], ["bad",
 * "notsure"], ["great", "good"]].
 *
 * - "bad", "good", and "ok" each occur 2 times.
 *
 * - The output is "bad" because it is the lexicographically smallest amongst the words with the highest
 * frequency.
 *
 * Constraints:
 *
 * - 1 <= responses.length <= 1000
 *
 * - 1 <= responses[i].length <= 1000
 *
 * - 1 <= responses[i][j].length <= 10
 *
 * - responses[i][j] consists of only lowercase English letters
 */
public class Solution3527_FindTheMostCommonResponse_Approach2 {
    public String findCommonResponse(List<List<String>> responses) {
        HashMap<String,Integer> map = new HashMap<String,Integer>();
        int n = responses.size();
        for(int i = 0;i<n;i++){
            int m = responses.get(i).size();
            HashSet<String> set = new HashSet<String>();
            for(int j = 0;j<m;j++)
                set.add(responses.get(i).get(j));
            for(String s:set)
                map.put(s,map.getOrDefault(s,0)+1);
        }
        int max = 0;
        String ans = "";
        for(Map.Entry<String,Integer> m:map.entrySet()){
            if(max < m.getValue()){
                ans = m.getKey();
                max = m.getValue();
            }
            else if( max == m.getValue()){
                if(ans.compareTo(m.getKey())>0){
                    ans = m.getKey();
                    max = m.getValue();
                }
            }
        }
        return  ans;
    }
}
