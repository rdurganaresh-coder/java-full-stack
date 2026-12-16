package leetcode.strings.lc_1773_count_items_matching_a_rule.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1773_CountItemsMatchingARule}.
 * Problem: Count Items Matching a Rule - https://leetcode.com/problems/count-items-matching-a-rule/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1773_CountItemsMatchingARuleTest {

    private final Solution1773_CountItemsMatchingARule solution = new Solution1773_CountItemsMatchingARule();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  items = [["phone","blue","pixel"],["computer","silver","lenovo"],["phone","gold","iphone"]], ruleKey = "color", ruleValue = "silver"
        // Output: 1
        List<List<String>> items = new ArrayList<>(List.of(List.of("phone", "blue", "pixel"), List.of("computer", "silver", "lenovo"), List.of("phone", "gold", "iphone")));
        String ruleKey = "color";
        String ruleValue = "silver";
        int expected = 1;

        int actual = solution.countMatches(items, ruleKey, ruleValue);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  items = [["phone","blue","pixel"],["computer","silver","phone"],["phone","gold","iphone"]], ruleKey = "type", ruleValue = "phone"
        // Output: 2
        List<List<String>> items = new ArrayList<>(List.of(List.of("phone", "blue", "pixel"), List.of("computer", "silver", "phone"), List.of("phone", "gold", "iphone")));
        String ruleKey = "type";
        String ruleValue = "phone";
        int expected = 2;

        int actual = solution.countMatches(items, ruleKey, ruleValue);

        assertEquals(expected, actual);
    }
}
