package leetcode.strings.lc_0937_reorder_data_in_log_files.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0937_ReorderDataInLogFiles}.
 * Problem: Reorder Data in Log Files - https://leetcode.com/problems/reorder-data-in-log-files/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0937_ReorderDataInLogFilesTest {

    private final Solution0937_ReorderDataInLogFiles solution = new Solution0937_ReorderDataInLogFiles();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  logs = ["dig1 8 1 5 1","let1 art can","dig2 3 6","let2 own kit dig","let3 art zero"]
        // Output: ["let1 art can","let3 art zero","let2 own kit dig","dig1 8 1 5 1","dig2 3 6"]
        String[] logs = new String[]{"dig1 8 1 5 1", "let1 art can", "dig2 3 6", "let2 own kit dig", "let3 art zero"};
        String[] expected = new String[]{"let1 art can", "let3 art zero", "let2 own kit dig", "dig1 8 1 5 1", "dig2 3 6"};

        String[] actual = solution.reorderLogFiles(logs);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  logs = ["a1 9 2 3 1","g1 act car","zo4 4 7","ab1 off key dog","a8 act zoo"]
        // Output: ["g1 act car","a8 act zoo","ab1 off key dog","a1 9 2 3 1","zo4 4 7"]
        String[] logs = new String[]{"a1 9 2 3 1", "g1 act car", "zo4 4 7", "ab1 off key dog", "a8 act zoo"};
        String[] expected = new String[]{"g1 act car", "a8 act zoo", "ab1 off key dog", "a1 9 2 3 1", "zo4 4 7"};

        String[] actual = solution.reorderLogFiles(logs);

        assertArrayEquals(expected, actual);
    }
}
