package leetcode.trees.lc_1268_search_suggestions_system.java;

// Problem: Search Suggestions System
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/search-suggestions-system/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1268 - Search Suggestions System (Medium)
 *
 * You are given an array of strings products and a string searchWord.
 *
 * Design a system that suggests at most three product names from products after each character of
 * searchWord is typed. Suggested products should have common prefix with searchWord. If there are more than
 * three products with a common prefix return the three lexicographically minimums products.
 *
 * Return a list of lists of the suggested products after each character of searchWord is typed.
 *
 * Example 1:
 *
 * Input: products = ["mobile","mouse","moneypot","monitor","mousepad"], searchWord = "mouse"
 * Output: [["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","m
 * ousepad"],["mouse","mousepad"]]
 * Explanation: products sorted lexicographically = ["mobile","moneypot","monitor","mouse","mousepad"].
 * After typing m and mo all products match and we show user ["mobile","moneypot","monitor"].
 * After typing mou, mous and mouse the system suggests ["mouse","mousepad"].
 *
 * Example 2:
 *
 * Input: products = ["havana"], searchWord = "havana"
 * Output: [["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]
 * Explanation: The only word "havana" will be always suggested while typing the search word.
 *
 * Constraints:
 *
 * - 1 <= products.length <= 1000
 *
 * - 1 <= products[i].length <= 3000
 *
 * - 1 <= sum(products[i].length) <= 2 * 10^4
 *
 * - All the strings of products are unique.
 *
 * - products[i] consists of lowercase English letters.
 *
 * - 1 <= searchWord.length <= 1000
 *
 * - searchWord consists of lowercase English letters.
 */
public class Solution1268_SearchSuggestionsSystem_Approach3 {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        List<List<String>> res = new ArrayList<>();
        Arrays.sort(products);

        int l = 0;
        int r = products.length - 1;
        for (int i = 0; i < searchWord.length(); i++) {
            while (l <= r && (products[l].length() <= i || products[l].charAt(i) != searchWord.charAt(i)))
                l++;
            while (l <= r && (products[r].length() <= i || products[r].charAt(i) != searchWord.charAt(i)))
                r--;
                
            List<String> list = new ArrayList<>();
            for (int j = l; j < l + 3 && j <= r; j++) {
                list.add(products[j]);
            }
            res.add(list);
        }
        return res;
    }
}
