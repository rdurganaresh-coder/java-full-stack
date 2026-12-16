package leetcode.strings.lc_1169_invalid_transactions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1169_InvalidTransactions}.
 * Problem: Invalid Transactions - https://leetcode.com/problems/invalid-transactions/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1169_InvalidTransactionsTest {

    private final Solution1169_InvalidTransactions solution = new Solution1169_InvalidTransactions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  transactions = ["alice,20,800,mtv","alice,50,100,beijing"]
        // Output: ["alice,20,800,mtv","alice,50,100,beijing"]
        String[] transactions = new String[]{"alice,20,800,mtv", "alice,50,100,beijing"};
        List<String> expected = List.of("alice,20,800,mtv", "alice,50,100,beijing");

        List<String> actual = solution.invalidTransactions(transactions);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  transactions = ["alice,20,800,mtv","alice,50,1200,mtv"]
        // Output: ["alice,50,1200,mtv"]
        String[] transactions = new String[]{"alice,20,800,mtv", "alice,50,1200,mtv"};
        List<String> expected = List.of("alice,50,1200,mtv");

        List<String> actual = solution.invalidTransactions(transactions);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  transactions = ["alice,20,800,mtv","bob,50,1200,mtv"]
        // Output: ["bob,50,1200,mtv"]
        String[] transactions = new String[]{"alice,20,800,mtv", "bob,50,1200,mtv"};
        List<String> expected = List.of("bob,50,1200,mtv");

        List<String> actual = solution.invalidTransactions(transactions);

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
