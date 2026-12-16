package leetcode.strings.lc_3295_report_spam_message.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3295_ReportSpamMessage}.
 * Problem: Report Spam Message - https://leetcode.com/problems/report-spam-message/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3295_ReportSpamMessageTest {

    private final Solution3295_ReportSpamMessage solution = new Solution3295_ReportSpamMessage();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  message = ["hello","world","leetcode"], bannedWords = ["world","hello"]
        // Output: true
        String[] message = new String[]{"hello", "world", "leetcode"};
        String[] bannedWords = new String[]{"world", "hello"};
        boolean expected = true;

        boolean actual = solution.reportSpam(message, bannedWords);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  message = ["hello","programming","fun"], bannedWords = ["world","programming","leetcode"]
        // Output: false
        String[] message = new String[]{"hello", "programming", "fun"};
        String[] bannedWords = new String[]{"world", "programming", "leetcode"};
        boolean expected = false;

        boolean actual = solution.reportSpam(message, bannedWords);

        assertEquals(expected, actual);
    }
}
