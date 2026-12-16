package leetcode.stacks_queues.lc_1598_crawler_log_folder.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1598_CrawlerLogFolder_Approach1}.
 * Problem: Crawler Log Folder - https://leetcode.com/problems/crawler-log-folder/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1598_CrawlerLogFolder_Approach1Test {

    private final Solution1598_CrawlerLogFolder_Approach1 solution = new Solution1598_CrawlerLogFolder_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  logs = ["d1/","d2/","../","d21/","./"]
        // Output: 2
        String[] logs = new String[]{"d1/", "d2/", "../", "d21/", "./"};
        int expected = 2;

        int actual = solution.minOperations(logs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  logs = ["d1/","d2/","./","d3/","../","d31/"]
        // Output: 3
        String[] logs = new String[]{"d1/", "d2/", "./", "d3/", "../", "d31/"};
        int expected = 3;

        int actual = solution.minOperations(logs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  logs = ["d1/","../","../","../"]
        // Output: 0
        String[] logs = new String[]{"d1/", "../", "../", "../"};
        int expected = 0;

        int actual = solution.minOperations(logs);

        assertEquals(expected, actual);
    }
}
