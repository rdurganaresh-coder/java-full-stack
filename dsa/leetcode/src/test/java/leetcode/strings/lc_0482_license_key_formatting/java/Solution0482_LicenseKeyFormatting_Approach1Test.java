package leetcode.strings.lc_0482_license_key_formatting.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0482_LicenseKeyFormatting_Approach1}.
 * Problem: License Key Formatting - https://leetcode.com/problems/license-key-formatting/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0482_LicenseKeyFormatting_Approach1Test {

    private final Solution0482_LicenseKeyFormatting_Approach1 solution = new Solution0482_LicenseKeyFormatting_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "5F3Z-2e-9-w", k = 4
        // Output: "5F3Z-2E9W"
        String s = "5F3Z-2e-9-w";
        int k = 4;
        String expected = "5F3Z-2E9W";

        String actual = solution.licenseKeyFormatting(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "2-5g-3-J", k = 2
        // Output: "2-5G-3J"
        String s = "2-5g-3-J";
        int k = 2;
        String expected = "2-5G-3J";

        String actual = solution.licenseKeyFormatting(s, k);

        assertEquals(expected, actual);
    }
}
