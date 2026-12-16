package leetcode.stacks_queues.lc_0388_longest_absolute_file_path.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0388_LongestAbsoluteFilePath}.
 * Problem: Longest Absolute File Path - https://leetcode.com/problems/longest-absolute-file-path/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0388_LongestAbsoluteFilePathTest {

    private final Solution0388_LongestAbsoluteFilePath solution = new Solution0388_LongestAbsoluteFilePath();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  input = "dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext"
        // Output: 20
        String input = "dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext";
        int expected = 20;

        int actual = solution.lengthLongestPath(input);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  input = "dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext"
        // Output: 32
        String input = "dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext";
        int expected = 32;

        int actual = solution.lengthLongestPath(input);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  input = "a"
        // Output: 0
        String input = "a";
        int expected = 0;

        int actual = solution.lengthLongestPath(input);

        assertEquals(expected, actual);
    }
}
