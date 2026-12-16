package leetcode.two_pointers.lc_0187_repeated_dna_sequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0187_RepeatedDnaSequences}.
 * Problem: Repeated DNA Sequences - https://leetcode.com/problems/repeated-dna-sequences/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0187_RepeatedDnaSequencesTest {

    private final Solution0187_RepeatedDnaSequences solution = new Solution0187_RepeatedDnaSequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
        // Output: ["AAAAACCCCC","CCCCCAAAAA"]
        String s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT";
        List<String> expected = List.of("AAAAACCCCC", "CCCCCAAAAA");

        List<String> actual = solution.findRepeatedDnaSequences(s);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "AAAAAAAAAAAAA"
        // Output: ["AAAAAAAAAA"]
        String s = "AAAAAAAAAAAAA";
        List<String> expected = List.of("AAAAAAAAAA");

        List<String> actual = solution.findRepeatedDnaSequences(s);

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
