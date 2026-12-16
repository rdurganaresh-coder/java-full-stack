package leetcode.strings.lc_0468_validate_ip_address.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0468_ValidateIpAddress_Approach1}.
 * Problem: Validate IP Address - https://leetcode.com/problems/validate-ip-address/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0468_ValidateIpAddress_Approach1Test {

    private final Solution0468_ValidateIpAddress_Approach1 solution = new Solution0468_ValidateIpAddress_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queryIP = "172.16.254.1"
        // Output: "IPv4"
        String IP = "172.16.254.1";
        String expected = "IPv4";

        String actual = solution.validIPAddress(IP);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queryIP = "2001:0db8:85a3:0:0:8A2E:0370:7334"
        // Output: "IPv6"
        String IP = "2001:0db8:85a3:0:0:8A2E:0370:7334";
        String expected = "IPv6";

        String actual = solution.validIPAddress(IP);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  queryIP = "256.256.256.256"
        // Output: "Neither"
        String IP = "256.256.256.256";
        String expected = "Neither";

        String actual = solution.validIPAddress(IP);

        assertEquals(expected, actual);
    }
}
