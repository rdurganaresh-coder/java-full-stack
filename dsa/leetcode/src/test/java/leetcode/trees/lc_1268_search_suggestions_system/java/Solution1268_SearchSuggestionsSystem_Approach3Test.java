package leetcode.trees.lc_1268_search_suggestions_system.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1268_SearchSuggestionsSystem_Approach3}.
 * Problem: Search Suggestions System - https://leetcode.com/problems/search-suggestions-system/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1268_SearchSuggestionsSystem_Approach3Test {

    private final Solution1268_SearchSuggestionsSystem_Approach3 solution = new Solution1268_SearchSuggestionsSystem_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  products = ["mobile","mouse","moneypot","monitor","mousepad"], searchWord = "mouse"
        // Output: [["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","mousepad"],["mouse","mousepad"]]
        String[] products = new String[]{"mobile", "mouse", "moneypot", "monitor", "mousepad"};
        String searchWord = "mouse";
        List<List<String>> expected = List.of(List.of("mobile", "moneypot", "monitor"), List.of("mobile", "moneypot", "monitor"), List.of("mouse", "mousepad"), List.of("mouse", "mousepad"), List.of("mouse", "mousepad"));

        List<List<String>> actual = solution.suggestedProducts(products, searchWord);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  products = ["havana"], searchWord = "havana"
        // Output: [["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]
        String[] products = new String[]{"havana"};
        String searchWord = "havana";
        List<List<String>> expected = List.of(List.of("havana"), List.of("havana"), List.of("havana"), List.of("havana"), List.of("havana"), List.of("havana"));

        List<List<String>> actual = solution.suggestedProducts(products, searchWord);

        assertEquals(expected, actual);
    }
}
