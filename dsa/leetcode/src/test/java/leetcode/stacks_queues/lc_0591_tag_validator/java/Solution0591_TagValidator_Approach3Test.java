package leetcode.stacks_queues.lc_0591_tag_validator.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0591_TagValidator_Approach3}.
 * Problem: Tag Validator - https://leetcode.com/problems/tag-validator/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0591_TagValidator_Approach3Test {

    private final Solution0591_TagValidator_Approach3 solution = new Solution0591_TagValidator_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  code = "<DIV>This is the first line <![CDATA[<div>]]></DIV>"
        // Output: true
        String code = "<DIV>This is the first line <![CDATA[<div>]]></DIV>";
        boolean expected = true;

        boolean actual = solution.isValid(code);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  code = "<DIV>>>  ![cdata[]] <![CDATA[<div>]>]]>]]>>]</DIV>"
        // Output: true
        String code = "<DIV>>>  ![cdata[]] <![CDATA[<div>]>]]>]]>>]</DIV>";
        boolean expected = true;

        boolean actual = solution.isValid(code);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  code = "<A>  <B> </A>   </B>"
        // Output: false
        String code = "<A>  <B> </A>   </B>";
        boolean expected = false;

        boolean actual = solution.isValid(code);

        assertEquals(expected, actual);
    }
}
