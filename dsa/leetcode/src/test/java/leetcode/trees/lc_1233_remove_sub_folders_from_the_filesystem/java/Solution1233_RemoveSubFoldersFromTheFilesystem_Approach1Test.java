package leetcode.trees.lc_1233_remove_sub_folders_from_the_filesystem.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1}.
 * Problem: Remove Sub-Folders from the Filesystem - https://leetcode.com/problems/remove-sub-folders-from-the-filesystem/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1Test {

    private final Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1 solution = new Solution1233_RemoveSubFoldersFromTheFilesystem_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  folder = ["/a","/a/b","/c/d","/c/d/e","/c/f"]
        // Output: ["/a","/c/d","/c/f"]
        String[] folder = new String[]{"/a", "/a/b", "/c/d", "/c/d/e", "/c/f"};
        List<String> expected = List.of("/a", "/c/d", "/c/f");

        List<String> actual = solution.removeSubfolders(folder);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  folder = ["/a","/a/b/c","/a/b/d"]
        // Output: ["/a"]
        String[] folder = new String[]{"/a", "/a/b/c", "/a/b/d"};
        List<String> expected = List.of("/a");

        List<String> actual = solution.removeSubfolders(folder);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  folder = ["/a/b/c","/a/b/ca","/a/b/d"]
        // Output: ["/a/b/c","/a/b/ca","/a/b/d"]
        String[] folder = new String[]{"/a/b/c", "/a/b/ca", "/a/b/d"};
        List<String> expected = List.of("/a/b/c", "/a/b/ca", "/a/b/d");

        List<String> actual = solution.removeSubfolders(folder);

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
