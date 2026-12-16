package leetcode.arrays.lc_2150_find_all_lonely_numbers_in_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2150_FindAllLonelyNumbersInTheArray}.
 * Problem: Find All Lonely Numbers in the Array - https://leetcode.com/problems/find-all-lonely-numbers-in-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2150_FindAllLonelyNumbersInTheArrayTest {

    private final Solution2150_FindAllLonelyNumbersInTheArray solution = new Solution2150_FindAllLonelyNumbersInTheArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,6,5,8]
        // Output: [10,8]
        int[] nums = new int[]{10, 6, 5, 8};
        List<Integer> expected = List.of(10, 8);

        List<Integer> actual = solution.findLonely(nums);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,5,3]
        // Output: [1,5]
        int[] nums = new int[]{1, 3, 5, 3};
        List<Integer> expected = List.of(1, 5);

        List<Integer> actual = solution.findLonely(nums);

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
