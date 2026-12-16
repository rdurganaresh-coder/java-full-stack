package leetcode.trees.lc_0140_word_break_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0140_WordBreakIi_Approach3}.
 * Problem: Word Break II - https://leetcode.com/problems/word-break-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0140_WordBreakIi_Approach3Test {

    private final Solution0140_WordBreakIi_Approach3 solution = new Solution0140_WordBreakIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
        // Output: ["cats and dog","cat sand dog"]
        String s = "catsanddog";
        List<String> wordDict = new ArrayList<>(List.of("cat", "cats", "and", "sand", "dog"));
        List<String> expected = List.of("cats and dog", "cat sand dog");

        List<String> actual = solution.wordBreak(s, wordDict);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
        // Output: ["pine apple pen apple","pineapple pen apple","pine applepen apple"]
        String s = "pineapplepenapple";
        List<String> wordDict = new ArrayList<>(List.of("apple", "pen", "applepen", "pine", "pineapple"));
        List<String> expected = List.of("pine apple pen apple", "pineapple pen apple", "pine applepen apple");

        List<String> actual = solution.wordBreak(s, wordDict);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
        // Output: []
        String s = "catsandog";
        List<String> wordDict = new ArrayList<>(List.of("cats", "dog", "sand", "and", "cat"));
        List<String> expected = List.of();

        List<String> actual = solution.wordBreak(s, wordDict);

        assertSameElements(expected, actual);
    }

    // ---- helper: "any order" answers. Top-level order is always ignored; if the strict check fails, inner order is ignored too ----
    private static void assertSameElements(Object expected, Object actual) {
        if (canonicalSorted(expected, false).equals(canonicalSorted(actual, false))) return;
        assertEquals(canonicalSorted(expected, true), canonicalSorted(actual, true));
    }

    private static List<String> canonicalSorted(Object container, boolean sortInner) {
        List<String> out = children(container, sortInner);
        Collections.sort(out);
        return out;
    }

    private static List<String> children(Object container, boolean sortInner) {
        List<String> out = new ArrayList<>();
        if (container instanceof Collection) {
            for (Object e : (Collection<?>) container) out.add(canonical(e, sortInner));
        } else if (container != null && container.getClass().isArray()) {
            for (int i = 0; i < Array.getLength(container); i++) out.add(canonical(Array.get(container, i), sortInner));
        }
        return out;
    }

    private static String canonical(Object e, boolean sortInner) {
        if (e instanceof Collection || (e != null && e.getClass().isArray())) {
            List<String> parts = children(e, sortInner);
            if (sortInner) Collections.sort(parts);
            return parts.toString();
        }
        return String.valueOf(e);
    }
}
