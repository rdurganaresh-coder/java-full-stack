package leetcode.strings.lc_0722_remove_comments.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0722_RemoveComments_Approach1}.
 * Problem: Remove Comments - https://leetcode.com/problems/remove-comments/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0722_RemoveComments_Approach1Test {

    private final Solution0722_RemoveComments_Approach1 solution = new Solution0722_RemoveComments_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  source = ["/*Test program * /", "int main()", "{ ", "  // variable declaration ", "int a, b, c;", "/* This is a test", "   multiline  ", "   comment for ", "   testing * /", "a = b + c;", "}"]
        // Output: ["int main()","{ ","  ","int a, b, c;","a = b + c;","}"]
        String[] source = new String[]{"/*Test program */", "int main()", "{ ", "  // variable declaration ", "int a, b, c;", "/* This is a test", "   multiline  ", "   comment for ", "   testing */", "a = b + c;", "}"};
        List<String> expected = List.of("int main()", "{ ", "  ", "int a, b, c;", "a = b + c;", "}");

        List<String> actual = solution.removeComments(source);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  source = ["a/*comment", "line", "more_comment* /b"]
        // Output: ["ab"]
        String[] source = new String[]{"a/*comment", "line", "more_comment*/b"};
        List<String> expected = List.of("ab");

        List<String> actual = solution.removeComments(source);

        assertEquals(expected, actual);
    }
}
