package leetcode.strings.lc_2942_find_words_containing_character.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2942_FindWordsContainingCharacter_Approach2}.
 * Problem: Find Words Containing Character - https://leetcode.com/problems/find-words-containing-character/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2942_FindWordsContainingCharacter_Approach2Test {

    private final Solution2942_FindWordsContainingCharacter_Approach2 solution = new Solution2942_FindWordsContainingCharacter_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["leet","code"], x = "e"
        // Output: [0,1]
        String[] words = new String[]{"leet", "code"};
        char x = 'e';
        List<Integer> expected = List.of(0, 1);

        List<Integer> actual = solution.findWordsContaining(words, x);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["abc","bcd","aaaa","cbc"], x = "a"
        // Output: [0,2]
        String[] words = new String[]{"abc", "bcd", "aaaa", "cbc"};
        char x = 'a';
        List<Integer> expected = List.of(0, 2);

        List<Integer> actual = solution.findWordsContaining(words, x);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["abc","bcd","aaaa","cbc"], x = "z"
        // Output: []
        String[] words = new String[]{"abc", "bcd", "aaaa", "cbc"};
        char x = 'z';
        List<Integer> expected = List.of();

        List<Integer> actual = solution.findWordsContaining(words, x);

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
