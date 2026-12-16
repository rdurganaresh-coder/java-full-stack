package leetcode.heaps.lc_2456_most_popular_video_creator.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2456_MostPopularVideoCreator}.
 * Problem: Most Popular Video Creator - https://leetcode.com/problems/most-popular-video-creator/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2456_MostPopularVideoCreatorTest {

    private final Solution2456_MostPopularVideoCreator solution = new Solution2456_MostPopularVideoCreator();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  creators = ["alice","bob","alice","chris"], ids = ["one","two","three","four"], views = [5,10,5,4]
        // Output: [["alice","one"],["bob","two"]]
        String[] creators = new String[]{"alice", "bob", "alice", "chris"};
        String[] ids = new String[]{"one", "two", "three", "four"};
        int[] views = new int[]{5, 10, 5, 4};
        List<List<String>> expected = List.of(List.of("alice", "one"), List.of("bob", "two"));

        List<List<String>> actual = solution.mostPopularCreator(creators, ids, views);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  creators = ["alice","alice","alice"], ids = ["a","b","c"], views = [1,2,2]
        // Output: [["alice","b"]]
        String[] creators = new String[]{"alice", "alice", "alice"};
        String[] ids = new String[]{"a", "b", "c"};
        int[] views = new int[]{1, 2, 2};
        List<List<String>> expected = List.of(List.of("alice", "b"));

        List<List<String>> actual = solution.mostPopularCreator(creators, ids, views);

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
