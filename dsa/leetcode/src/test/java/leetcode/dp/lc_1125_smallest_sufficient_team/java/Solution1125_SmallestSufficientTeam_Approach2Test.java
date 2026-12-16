package leetcode.dp.lc_1125_smallest_sufficient_team.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1125_SmallestSufficientTeam_Approach2}.
 * Problem: Smallest Sufficient Team - https://leetcode.com/problems/smallest-sufficient-team/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1125_SmallestSufficientTeam_Approach2Test {

    private final Solution1125_SmallestSufficientTeam_Approach2 solution = new Solution1125_SmallestSufficientTeam_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  req_skills = ["java","nodejs","reactjs"], people = [["java"],["nodejs"],["nodejs","reactjs"]]
        // Output: [0,2]
        String[] req_skills = new String[]{"java", "nodejs", "reactjs"};
        List<List<String>> people = new ArrayList<>(List.of(List.of("java"), List.of("nodejs"), List.of("nodejs", "reactjs")));
        int[] expected = new int[]{0, 2};

        int[] actual = solution.smallestSufficientTeam(req_skills, people);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  req_skills = ["algorithms","math","java","reactjs","csharp","aws"], people = [["algorithms","math","java"],["algorithms","math","reactjs"],["java","csharp","aws"],["reactjs","csharp"],["csharp","math"],["aws","java"]]
        // Output: [1,2]
        String[] req_skills = new String[]{"algorithms", "math", "java", "reactjs", "csharp", "aws"};
        List<List<String>> people = new ArrayList<>(List.of(List.of("algorithms", "math", "java"), List.of("algorithms", "math", "reactjs"), List.of("java", "csharp", "aws"), List.of("reactjs", "csharp"), List.of("csharp", "math"), List.of("aws", "java")));
        int[] expected = new int[]{1, 2};

        int[] actual = solution.smallestSufficientTeam(req_skills, people);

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
