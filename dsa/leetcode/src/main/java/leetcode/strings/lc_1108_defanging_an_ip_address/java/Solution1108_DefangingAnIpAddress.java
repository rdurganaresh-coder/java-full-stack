package leetcode.strings.lc_1108_defanging_an_ip_address.java;

// Problem: Defanging an IP Address
// Approach 1/1: 😼 6 Major Languages + A little secret
// Source: https://leetcode.com/problems/defanging-an-ip-address/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1108 - Defanging an IP Address (Easy)
 *
 * Given a valid (IPv4) IP address, return a defanged version of that IP address.
 *
 * A defanged IP address replaces every period "." with "[.]".
 *
 * Example 1:
 *
 * Input: address = "1.1.1.1"
 * Output: "1[.]1[.]1[.]1"
 *
 * Example 2:
 *
 * Input: address = "255.100.50.0"
 * Output: "255[.]100[.]50[.]0"
 *
 * Constraints:
 *
 * - The given address is a valid IPv4 address.
 */
public class Solution1108_DefangingAnIpAddress {
    public String defangIPaddr(String address) {
        return address.replace(".","[.]");
    }
}
