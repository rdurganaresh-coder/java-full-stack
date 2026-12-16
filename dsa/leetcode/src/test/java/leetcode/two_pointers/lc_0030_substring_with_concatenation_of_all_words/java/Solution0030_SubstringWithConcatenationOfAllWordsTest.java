package leetcode.two_pointers.lc_0030_substring_with_concatenation_of_all_words.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0030_SubstringWithConcatenationOfAllWords}.
 * Problem: Substring with Concatenation of All Words - https://leetcode.com/problems/substring-with-concatenation-of-all-words/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0030_SubstringWithConcatenationOfAllWordsTest {

    private final Solution0030_SubstringWithConcatenationOfAllWords solution = new Solution0030_SubstringWithConcatenationOfAllWords();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "barfoothefoobarman", words = ["foo","bar"]
        // Output: [0,9]
        String s = "barfoothefoobarman";
        String[] words = new String[]{"foo", "bar"};
        List<Integer> expected = List.of(0, 9);

        List<Integer> actual = solution.findSubstring(s, words);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "wordgoodgoodgoodbestword", words = ["word","good","best","word"]
        // Output: []
        String s = "wordgoodgoodgoodbestword";
        String[] words = new String[]{"word", "good", "best", "word"};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.findSubstring(s, words);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "barfoofoobarthefoobarman", words = ["bar","foo","the"]
        // Output: [6,9,12]
        String s = "barfoofoobarthefoobarman";
        String[] words = new String[]{"bar", "foo", "the"};
        List<Integer> expected = List.of(6, 9, 12);

        List<Integer> actual = solution.findSubstring(s, words);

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
