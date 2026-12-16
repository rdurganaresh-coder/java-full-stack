package leetcode.backtracking.lc_0301_remove_invalid_parentheses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0301_RemoveInvalidParentheses_Approach1}.
 * Problem: Remove Invalid Parentheses - https://leetcode.com/problems/remove-invalid-parentheses/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0301_RemoveInvalidParentheses_Approach1Test {

    private final Solution0301_RemoveInvalidParentheses_Approach1 solution = new Solution0301_RemoveInvalidParentheses_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "()())()"
        // Output: ["(())()","()()()"]
        String s = "()())()";
        List<String> expected = List.of("(())()", "()()()");

        List<String> actual = solution.removeInvalidParentheses(s);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "(a)())()"
        // Output: ["(a())()","(a)()()"]
        String s = "(a)())()";
        List<String> expected = List.of("(a())()", "(a)()()");

        List<String> actual = solution.removeInvalidParentheses(s);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = ")("
        // Output: [""]
        String s = ")(";
        List<String> expected = List.of("");

        List<String> actual = solution.removeInvalidParentheses(s);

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
