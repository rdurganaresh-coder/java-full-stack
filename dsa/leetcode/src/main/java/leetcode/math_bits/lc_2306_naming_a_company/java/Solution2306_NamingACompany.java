package leetcode.math_bits.lc_2306_naming_a_company.java;

// Problem: Naming a Company
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/naming-a-company/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2306 - Naming a Company (Hard)
 *
 * You are given an array of strings ideas that represents a list of names to be used in the process of
 * naming a company. The process of naming a company is as follows:
 *
 * - Choose 2 distinct names from ideas, call them idea_A and idea_B.
 *
 * - Swap the first letters of idea_A and idea_B with each other.
 *
 * - If both of the new names are not found in the original ideas, then the name idea_A idea_B (the
 * concatenation of idea_A and idea_B, separated by a space) is a valid company name.
 *
 * - Otherwise, it is not a valid name.
 *
 * Return the number of distinct valid names for the company.
 *
 * Example 1:
 *
 * Input: ideas = ["coffee","donuts","time","toffee"]
 * Output: 6
 * Explanation: The following selections are valid:
 * - ("coffee", "donuts"): The company name created is "doffee conuts".
 * - ("donuts", "coffee"): The company name created is "conuts doffee".
 * - ("donuts", "time"): The company name created is "tonuts dime".
 * - ("donuts", "toffee"): The company name created is "tonuts doffee".
 * - ("time", "donuts"): The company name created is "dime tonuts".
 * - ("toffee", "donuts"): The company name created is "doffee tonuts".
 * Therefore, there are a total of 6 distinct company names.
 *
 * The following are some examples of invalid selections:
 * - ("coffee", "time"): The name "toffee" formed after swapping already exists in the original array.
 * - ("time", "toffee"): Both names are still the same after swapping and exist in the original array.
 * - ("coffee", "toffee"): Both names formed after swapping already exist in the original array.
 *
 * Example 2:
 *
 * Input: ideas = ["lack","back"]
 * Output: 0
 * Explanation: There are no valid selections. Therefore, 0 is returned.
 *
 * Constraints:
 *
 * - 2 <= ideas.length <= 5 * 10^4
 *
 * - 1 <= ideas[i].length <= 10
 *
 * - ideas[i] consists of lowercase English letters.
 *
 * - All the strings in ideas are unique.
 */
public class Solution2306_NamingACompany {
    public long distinctNames(String[] ideas) {
        Map<Character, Set<String>> map = new HashMap<>();
        for (String s : ideas) {
            char key = s.charAt(0);
            String val = s.substring(1, s.length());
            Set<String> set = map.getOrDefault(key, new HashSet<>());
            set.add(val);
            map.put(key, set);
        }

        long res = 0;
        for (char key1 : map.keySet()) {
            Set<String> set1 = map.get(key1);
            for (char key2 : map.keySet()) {
                if (key1 == key2) continue;
                Set<String> set2 = map.get(key2);
                int overlap = 0;
                for (String s : set1) {
                    if (set2.contains(s)) overlap++;
                }
                res += (set1.size() - overlap) * (set2.size() - overlap);
            }
        }
        return res;
    }
}
