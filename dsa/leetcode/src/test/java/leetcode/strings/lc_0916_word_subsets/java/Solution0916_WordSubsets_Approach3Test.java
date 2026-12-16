package leetcode.strings.lc_0916_word_subsets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0916_WordSubsets_Approach3}.
 * Problem: Word Subsets - https://leetcode.com/problems/word-subsets/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0916_WordSubsets_Approach3Test {

    private final Solution0916_WordSubsets_Approach3 solution = new Solution0916_WordSubsets_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["e","o"]
        // Output: ["facebook","google","leetcode"]
        String[] words1 = new String[]{"amazon", "apple", "facebook", "google", "leetcode"};
        String[] words2 = new String[]{"e", "o"};
        List<String> expected = List.of("facebook", "google", "leetcode");

        List<String> actual = solution.wordSubsets(words1, words2);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["lc","eo"]
        // Output: ["leetcode"]
        String[] words1 = new String[]{"amazon", "apple", "facebook", "google", "leetcode"};
        String[] words2 = new String[]{"lc", "eo"};
        List<String> expected = List.of("leetcode");

        List<String> actual = solution.wordSubsets(words1, words2);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words1 = ["acaac","cccbb","aacbb","caacc","bcbbb"], words2 = ["c","cc","b"]
        // Output: ["cccbb"]
        String[] words1 = new String[]{"acaac", "cccbb", "aacbb", "caacc", "bcbbb"};
        String[] words2 = new String[]{"c", "cc", "b"};
        List<String> expected = List.of("cccbb");

        List<String> actual = solution.wordSubsets(words1, words2);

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
