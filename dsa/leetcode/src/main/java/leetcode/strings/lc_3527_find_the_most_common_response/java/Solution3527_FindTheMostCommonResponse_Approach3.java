package leetcode.strings.lc_3527_find_the_most_common_response.java;

// Problem: Find the Most Common Response
// Approach 3/3: HashMap || Beginner friendly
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
public class Solution3527_FindTheMostCommonResponse_Approach3 {
    public String findCommonResponse(List<List<String>> responses) {
        HashMap<String, Integer> map = new HashMap<>();
        for(List<String> list : responses){
            HashSet<String> set = new HashSet<>(list);
            for(String str : set){
                map.put(str, map.getOrDefault(str, 0) + 1);
            }
        }
        int maxFreq = 0;
        String ans = "";
        for(String response : map.keySet()){
            int freq = map.get(response);
            if(freq > maxFreq){
                maxFreq = freq;
                ans = response;
            }
            else if(freq == maxFreq && response.compareTo(ans) < 0){
                    ans = response;
            }
        }
        return ans;
    }
}
