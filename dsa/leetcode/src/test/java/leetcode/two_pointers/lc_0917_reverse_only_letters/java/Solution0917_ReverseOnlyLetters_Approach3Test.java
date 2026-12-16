package leetcode.two_pointers.lc_0917_reverse_only_letters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0917_ReverseOnlyLetters_Approach3}.
 * Problem: Reverse Only Letters - https://leetcode.com/problems/reverse-only-letters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0917_ReverseOnlyLetters_Approach3Test {

    private final Solution0917_ReverseOnlyLetters_Approach3 solution = new Solution0917_ReverseOnlyLetters_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ab-cd"
        // Output: "dc-ba"
        String s = "ab-cd";
        String expected = "dc-ba";

        String actual = solution.reverseOnlyLetters(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "a-bC-dEf-ghIj"
        // Output: "j-Ih-gfE-dCba"
        String s = "a-bC-dEf-ghIj";
        String expected = "j-Ih-gfE-dCba";

        String actual = solution.reverseOnlyLetters(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "Test1ng-Leet=code-Q!"
        // Output: "Qedo1ct-eeLg=ntse-T!"
        String s = "Test1ng-Leet=code-Q!";
        String expected = "Qedo1ct-eeLg=ntse-T!";

        String actual = solution.reverseOnlyLetters(s);

        assertEquals(expected, actual);
    }
}
