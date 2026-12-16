package leetcode.backtracking.lc_0784_letter_case_permutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0784_LetterCasePermutation}.
 * Problem: Letter Case Permutation - https://leetcode.com/problems/letter-case-permutation/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0784_LetterCasePermutationTest {

    private final Solution0784_LetterCasePermutation solution = new Solution0784_LetterCasePermutation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "a1b2"
        // Output: ["a1b2","a1B2","A1b2","A1B2"]
        String s = "a1b2";
        List<String> expected = List.of("a1b2", "a1B2", "A1b2", "A1B2");

        List<String> actual = solution.letterCasePermutation(s);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "3z4"
        // Output: ["3z4","3Z4"]
        String s = "3z4";
        List<String> expected = List.of("3z4", "3Z4");

        List<String> actual = solution.letterCasePermutation(s);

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
