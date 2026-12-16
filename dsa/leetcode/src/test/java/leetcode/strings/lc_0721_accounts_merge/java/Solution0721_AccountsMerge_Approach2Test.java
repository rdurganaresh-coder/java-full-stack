package leetcode.strings.lc_0721_accounts_merge.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0721_AccountsMerge_Approach2}.
 * Problem: Accounts Merge - https://leetcode.com/problems/accounts-merge/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0721_AccountsMerge_Approach2Test {

    private final Solution0721_AccountsMerge_Approach2 solution = new Solution0721_AccountsMerge_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  accounts = [["John","johnsmith@mail.com","john_newyork@mail.com"],["John","johnsmith@mail.com","john00@mail.com"],["Mary","mary@mail.com"],["John","johnnybravo@mail.com"]]
        // Output: [["John","john00@mail.com","john_newyork@mail.com","johnsmith@mail.com"],["Mary","mary@mail.com"],["John","johnnybravo@mail.com"]]
        List<List<String>> accountList = new ArrayList<>(List.of(List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"), List.of("John", "johnsmith@mail.com", "john00@mail.com"), List.of("Mary", "mary@mail.com"), List.of("John", "johnnybravo@mail.com")));
        List<List<String>> expected = List.of(List.of("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"), List.of("Mary", "mary@mail.com"), List.of("John", "johnnybravo@mail.com"));

        List<List<String>> actual = solution.accountsMerge(accountList);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  accounts = [["Gabe","Gabe0@m.co","Gabe3@m.co","Gabe1@m.co"],["Kevin","Kevin3@m.co","Kevin5@m.co","Kevin0@m.co"],["Ethan","Ethan5@m.co","Ethan4@m.co","Ethan0@m.co"],["Hanzo","Hanzo3@m.co","Hanzo1@m.co","Hanzo0@m.co"],["Fern","Fern5@m.co","Fern1@m.co","Fern0@m.co"]]
        // Output: [["Ethan","Ethan0@m.co","Ethan4@m.co","Ethan5@m.co"],["Gabe","Gabe0@m.co","Gabe1@m.co","Gabe3@m.co"],["Hanzo","Hanzo0@m.co","Hanzo1@m.co","Hanzo3@m.co"],["Kevin","Kevin0@m.co","Kevin3@m.co","Kevin5@m.co"],["Fern","Fern0@m.co","Fern1@m.co","Fern5@m.co"]]
        List<List<String>> accountList = new ArrayList<>(List.of(List.of("Gabe", "Gabe0@m.co", "Gabe3@m.co", "Gabe1@m.co"), List.of("Kevin", "Kevin3@m.co", "Kevin5@m.co", "Kevin0@m.co"), List.of("Ethan", "Ethan5@m.co", "Ethan4@m.co", "Ethan0@m.co"), List.of("Hanzo", "Hanzo3@m.co", "Hanzo1@m.co", "Hanzo0@m.co"), List.of("Fern", "Fern5@m.co", "Fern1@m.co", "Fern0@m.co")));
        List<List<String>> expected = List.of(List.of("Ethan", "Ethan0@m.co", "Ethan4@m.co", "Ethan5@m.co"), List.of("Gabe", "Gabe0@m.co", "Gabe1@m.co", "Gabe3@m.co"), List.of("Hanzo", "Hanzo0@m.co", "Hanzo1@m.co", "Hanzo3@m.co"), List.of("Kevin", "Kevin0@m.co", "Kevin3@m.co", "Kevin5@m.co"), List.of("Fern", "Fern0@m.co", "Fern1@m.co", "Fern5@m.co"));

        List<List<String>> actual = solution.accountsMerge(accountList);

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
