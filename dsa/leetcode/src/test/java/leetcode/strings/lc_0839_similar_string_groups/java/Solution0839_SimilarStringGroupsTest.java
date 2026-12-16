package leetcode.strings.lc_0839_similar_string_groups.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0839_SimilarStringGroups}.
 * Problem: Similar String Groups - https://leetcode.com/problems/similar-string-groups/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0839_SimilarStringGroupsTest {

    private final Solution0839_SimilarStringGroups solution = new Solution0839_SimilarStringGroups();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strs = ["tars","rats","arts","star"]
        // Output: 2
        String[] strs = new String[]{"tars", "rats", "arts", "star"};
        int expected = 2;

        int actual = solution.numSimilarGroups(strs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strs = ["omv","ovm"]
        // Output: 1
        String[] strs = new String[]{"omv", "ovm"};
        int expected = 1;

        int actual = solution.numSimilarGroups(strs);

        assertEquals(expected, actual);
    }
}
