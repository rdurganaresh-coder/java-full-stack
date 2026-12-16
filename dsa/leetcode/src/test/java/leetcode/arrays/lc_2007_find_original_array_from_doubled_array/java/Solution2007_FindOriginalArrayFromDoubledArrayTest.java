package leetcode.arrays.lc_2007_find_original_array_from_doubled_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2007_FindOriginalArrayFromDoubledArray}.
 * Problem: Find Original Array From Doubled Array - https://leetcode.com/problems/find-original-array-from-doubled-array/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2007_FindOriginalArrayFromDoubledArrayTest {

    private final Solution2007_FindOriginalArrayFromDoubledArray solution = new Solution2007_FindOriginalArrayFromDoubledArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  changed = [1,3,4,2,6,8]
        // Output: [1,3,4]
        int[] changed = new int[]{1, 3, 4, 2, 6, 8};
        int[] expected = new int[]{1, 3, 4};

        int[] actual = solution.findOriginalArray(changed);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  changed = [6,3,0,1]
        // Output: []
        int[] changed = new int[]{6, 3, 0, 1};
        int[] expected = new int[]{};

        int[] actual = solution.findOriginalArray(changed);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  changed = [1]
        // Output: []
        int[] changed = new int[]{1};
        int[] expected = new int[]{};

        int[] actual = solution.findOriginalArray(changed);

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
