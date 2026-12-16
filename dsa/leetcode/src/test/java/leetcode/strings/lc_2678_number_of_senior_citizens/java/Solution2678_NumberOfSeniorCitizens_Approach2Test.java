package leetcode.strings.lc_2678_number_of_senior_citizens.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2678_NumberOfSeniorCitizens_Approach2}.
 * Problem: Number of Senior Citizens - https://leetcode.com/problems/number-of-senior-citizens/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2678_NumberOfSeniorCitizens_Approach2Test {

    private final Solution2678_NumberOfSeniorCitizens_Approach2 solution = new Solution2678_NumberOfSeniorCitizens_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  details = ["7868190130M7522","5303914400F9211","9273338290F4010"]
        // Output: 2
        String[] details = new String[]{"7868190130M7522", "5303914400F9211", "9273338290F4010"};
        int expected = 2;

        int actual = solution.countSeniors(details);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  details = ["1313579440F2036","2921522980M5644"]
        // Output: 0
        String[] details = new String[]{"1313579440F2036", "2921522980M5644"};
        int expected = 0;

        int actual = solution.countSeniors(details);

        assertEquals(expected, actual);
    }
}
