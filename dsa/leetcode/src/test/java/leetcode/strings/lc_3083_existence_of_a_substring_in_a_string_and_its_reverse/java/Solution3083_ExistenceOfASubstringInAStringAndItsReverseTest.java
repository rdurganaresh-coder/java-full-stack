package leetcode.strings.lc_3083_existence_of_a_substring_in_a_string_and_its_reverse.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3083_ExistenceOfASubstringInAStringAndItsReverse}.
 * Problem: Existence of a Substring in a String and Its Reverse - https://leetcode.com/problems/existence-of-a-substring-in-a-string-and-its-reverse/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3083_ExistenceOfASubstringInAStringAndItsReverseTest {

    private final Solution3083_ExistenceOfASubstringInAStringAndItsReverse solution = new Solution3083_ExistenceOfASubstringInAStringAndItsReverse();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcode"
        // Output: true
        String s = "leetcode";
        boolean expected = true;

        boolean actual = solution.isSubstringPresent(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcba"
        // Output: true
        String s = "abcba";
        boolean expected = true;

        boolean actual = solution.isSubstringPresent(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "abcd"
        // Output: false
        String s = "abcd";
        boolean expected = false;

        boolean actual = solution.isSubstringPresent(s);

        assertEquals(expected, actual);
    }
}
