package leetcode.strings.lc_0831_masking_personal_information.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0831_MaskingPersonalInformation}.
 * Problem: Masking Personal Information - https://leetcode.com/problems/masking-personal-information/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0831_MaskingPersonalInformationTest {

    private final Solution0831_MaskingPersonalInformation solution = new Solution0831_MaskingPersonalInformation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "LeetCode@LeetCode.com"
        // Output: "l*****e@leetcode.com"
        String s = "LeetCode@LeetCode.com";
        String expected = "l*****e@leetcode.com";

        String actual = solution.maskPII(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "AB@qq.com"
        // Output: "a*****b@qq.com"
        String s = "AB@qq.com";
        String expected = "a*****b@qq.com";

        String actual = solution.maskPII(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1(234)567-890"
        // Output: "***-***-7890"
        String s = "1(234)567-890";
        String expected = "***-***-7890";

        String actual = solution.maskPII(s);

        assertEquals(expected, actual);
    }
}
