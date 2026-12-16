package leetcode.strings.lc_3527_find_the_most_common_response.java;

// Problem: Find the Most Common Response
// Approach 1/3: ✅ Easy to Understand Java Solution - Detailed Explanation !!!! 🧠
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
public class Solution3527_FindTheMostCommonResponse_Approach1 {
    public String findCommonResponse(List<List<String>> responses) {
        
        // Map to store how many days each response appears in
        Map<String, Integer> map = new HashMap<>();

        // Go through each day's list of responses
        for(List<String> day :responses)
        {

            // Use a Set to remove duplicate responses from the same day
            Set<String> set = new HashSet<>();
            for(String res : day)
            {
                set.add(res);
            }
            // For each unique response in this day
            for(String op : set)
            {
                // Increase its count by 1 (means it appeared on one more day)
                map.put(op,map.getOrDefault(op,0)+1);
            }
        }
    
    String ans = "";
    int max = 0;

    // Go through all responses in the map
    for(String key : map.keySet())
    {
        // If this response has higher count OR
        // same count but comes earlier alphabetically
        int freq = map.get(key);
        if(freq>max || (freq == max && key.compareTo(ans)<0))
        {
            max = freq;
            ans = key;
        }
    }
    
    return ans;
    }
}
