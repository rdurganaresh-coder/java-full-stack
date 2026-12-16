package leetcode.trees.lc_1948_delete_duplicate_folders_in_system.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1948_DeleteDuplicateFoldersInSystem_Approach1}.
 * Problem: Delete Duplicate Folders in System - https://leetcode.com/problems/delete-duplicate-folders-in-system/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1948_DeleteDuplicateFoldersInSystem_Approach1Test {

    private final Solution1948_DeleteDuplicateFoldersInSystem_Approach1 solution = new Solution1948_DeleteDuplicateFoldersInSystem_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  paths = [["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]
        // Output: [["d"],["d","a"]]
        List<List<String>> paths = new ArrayList<>(List.of(List.of("a"), List.of("c"), List.of("d"), List.of("a", "b"), List.of("c", "b"), List.of("d", "a")));
        List<List<String>> expected = List.of(List.of("d"), List.of("d", "a"));

        List<List<String>> actual = solution.deleteDuplicateFolder(paths);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  paths = [["a"],["c"],["a","b"],["c","b"],["a","b","x"],["a","b","x","y"],["w"],["w","y"]]
        // Output: [["c"],["c","b"],["a"],["a","b"]]
        List<List<String>> paths = new ArrayList<>(List.of(List.of("a"), List.of("c"), List.of("a", "b"), List.of("c", "b"), List.of("a", "b", "x"), List.of("a", "b", "x", "y"), List.of("w"), List.of("w", "y")));
        List<List<String>> expected = List.of(List.of("c"), List.of("c", "b"), List.of("a"), List.of("a", "b"));

        List<List<String>> actual = solution.deleteDuplicateFolder(paths);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  paths = [["a","b"],["c","d"],["c"],["a"]]
        // Output: [["c"],["c","d"],["a"],["a","b"]]
        List<List<String>> paths = new ArrayList<>(List.of(List.of("a", "b"), List.of("c", "d"), List.of("c"), List.of("a")));
        List<List<String>> expected = List.of(List.of("c"), List.of("c", "d"), List.of("a"), List.of("a", "b"));

        List<List<String>> actual = solution.deleteDuplicateFolder(paths);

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
