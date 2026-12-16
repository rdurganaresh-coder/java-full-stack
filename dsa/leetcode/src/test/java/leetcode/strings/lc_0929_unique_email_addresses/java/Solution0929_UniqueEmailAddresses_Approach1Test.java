package leetcode.strings.lc_0929_unique_email_addresses.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0929_UniqueEmailAddresses_Approach1}.
 * Problem: Unique Email Addresses - https://leetcode.com/problems/unique-email-addresses/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0929_UniqueEmailAddresses_Approach1Test {

    private final Solution0929_UniqueEmailAddresses_Approach1 solution = new Solution0929_UniqueEmailAddresses_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  emails = ["test.email+alex@leetcode.com","test.e.mail+bob.cathy@leetcode.com","testemail+david@lee.tcode.com"]
        // Output: 2
        String[] emails = new String[]{"test.email+alex@leetcode.com", "test.e.mail+bob.cathy@leetcode.com", "testemail+david@lee.tcode.com"};
        int expected = 2;

        int actual = solution.numUniqueEmails(emails);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  emails = ["a@leetcode.com","b@leetcode.com","c@leetcode.com"]
        // Output: 3
        String[] emails = new String[]{"a@leetcode.com", "b@leetcode.com", "c@leetcode.com"};
        int expected = 3;

        int actual = solution.numUniqueEmails(emails);

        assertEquals(expected, actual);
    }
}
