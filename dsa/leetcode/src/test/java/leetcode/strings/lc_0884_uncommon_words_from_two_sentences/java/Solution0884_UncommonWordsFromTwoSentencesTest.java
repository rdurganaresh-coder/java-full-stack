package leetcode.strings.lc_0884_uncommon_words_from_two_sentences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0884_UncommonWordsFromTwoSentences}.
 * Problem: Uncommon Words from Two Sentences - https://leetcode.com/problems/uncommon-words-from-two-sentences/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0884_UncommonWordsFromTwoSentencesTest {

    private final Solution0884_UncommonWordsFromTwoSentences solution = new Solution0884_UncommonWordsFromTwoSentences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "this apple is sweet", s2 = "this apple is sour"
        // Output: ["sweet","sour"]
        String A = "this apple is sweet";
        String B = "this apple is sour";
        String[] expected = new String[]{"sweet", "sour"};

        String[] actual = solution.uncommonFromSentences(A, B);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "apple apple", s2 = "banana"
        // Output: ["banana"]
        String A = "apple apple";
        String B = "banana";
        String[] expected = new String[]{"banana"};

        String[] actual = solution.uncommonFromSentences(A, B);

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
