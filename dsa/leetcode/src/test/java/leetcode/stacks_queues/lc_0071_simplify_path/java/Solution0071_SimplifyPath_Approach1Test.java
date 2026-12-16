package leetcode.stacks_queues.lc_0071_simplify_path.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0071_SimplifyPath_Approach1}.
 * Problem: Simplify Path - https://leetcode.com/problems/simplify-path/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0071_SimplifyPath_Approach1Test {

    private final Solution0071_SimplifyPath_Approach1 solution = new Solution0071_SimplifyPath_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  path = "/home/"
        // Output: "/home"
        String path = "/home/";
        String expected = "/home";

        String actual = solution.simplifyPath(path);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  path = "/home//foo/"
        // Output: "/home/foo"
        String path = "/home//foo/";
        String expected = "/home/foo";

        String actual = solution.simplifyPath(path);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  path = "/home/user/Documents/../Pictures"
        // Output: "/home/user/Pictures"
        String path = "/home/user/Documents/../Pictures";
        String expected = "/home/user/Pictures";

        String actual = solution.simplifyPath(path);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  path = "/../"
        // Output: "/"
        String path = "/../";
        String expected = "/";

        String actual = solution.simplifyPath(path);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 5")
    void example5() {
        // Input:  path = "/.../a/../b/c/../d/./"
        // Output: "/.../b/d"
        String path = "/.../a/../b/c/../d/./";
        String expected = "/.../b/d";

        String actual = solution.simplifyPath(path);

        assertEquals(expected, actual);
    }
}
