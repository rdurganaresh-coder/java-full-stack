package leetcode.strings.lc_1108_defanging_an_ip_address.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1108_DefangingAnIpAddress}.
 * Problem: Defanging an IP Address - https://leetcode.com/problems/defanging-an-ip-address/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1108_DefangingAnIpAddressTest {

    private final Solution1108_DefangingAnIpAddress solution = new Solution1108_DefangingAnIpAddress();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  address = "1.1.1.1"
        // Output: "1[.]1[.]1[.]1"
        String address = "1.1.1.1";
        String expected = "1[.]1[.]1[.]1";

        String actual = solution.defangIPaddr(address);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  address = "255.100.50.0"
        // Output: "255[.]100[.]50[.]0"
        String address = "255.100.50.0";
        String expected = "255[.]100[.]50[.]0";

        String actual = solution.defangIPaddr(address);

        assertEquals(expected, actual);
    }
}
