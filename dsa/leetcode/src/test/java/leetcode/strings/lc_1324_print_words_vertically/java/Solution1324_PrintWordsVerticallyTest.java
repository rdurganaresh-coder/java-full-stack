package leetcode.strings.lc_1324_print_words_vertically.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1324_PrintWordsVertically}.
 * Problem: Print Words Vertically - https://leetcode.com/problems/print-words-vertically/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1324_PrintWordsVerticallyTest {

    private final Solution1324_PrintWordsVertically solution = new Solution1324_PrintWordsVertically();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "HOW ARE YOU"
        // Output: ["HAY","ORO","WEU"]
        String s = "HOW ARE YOU";
        List<String> expected = List.of("HAY", "ORO", "WEU");

        List<String> actual = solution.printVertically(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "TO BE OR NOT TO BE"
        // Output: ["TBONTB","OEROOE","   T"]
        String s = "TO BE OR NOT TO BE";
        List<String> expected = List.of("TBONTB", "OEROOE", "   T");

        List<String> actual = solution.printVertically(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "CONTEST IS COMING"
        // Output: ["CIC","OSO","N M","T I","E N","S G","T"]
        String s = "CONTEST IS COMING";
        List<String> expected = List.of("CIC", "OSO", "N M", "T I", "E N", "S G", "T");

        List<String> actual = solution.printVertically(s);

        assertEquals(expected, actual);
    }
}
