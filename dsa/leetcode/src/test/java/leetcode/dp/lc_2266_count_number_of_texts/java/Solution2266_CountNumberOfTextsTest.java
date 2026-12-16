package leetcode.dp.lc_2266_count_number_of_texts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2266_CountNumberOfTexts}.
 * Problem: Count Number of Texts - https://leetcode.com/problems/count-number-of-texts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2266_CountNumberOfTextsTest {

    private final Solution2266_CountNumberOfTexts solution = new Solution2266_CountNumberOfTexts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pressedKeys = "22233"
        // Output: 8
        String s = "22233";
        int expected = 8;

        int actual = solution.countTexts(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pressedKeys = "222222222222222222222222222222222222"
        // Output: 82876089
        String s = "222222222222222222222222222222222222";
        int expected = 82876089;

        int actual = solution.countTexts(s);

        assertEquals(expected, actual);
    }
}
