package leetcode.math_bits.lc_0779_k_th_symbol_in_grammar.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0779_KThSymbolInGrammar_Approach3}.
 * Problem: K-th Symbol in Grammar - https://leetcode.com/problems/k-th-symbol-in-grammar/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0779_KThSymbolInGrammar_Approach3Test {

    private final Solution0779_KThSymbolInGrammar_Approach3 solution = new Solution0779_KThSymbolInGrammar_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, k = 1
        // Output: 0
        int n = 1;
        int k = 1;
        int expected = 0;

        int actual = solution.kthGrammar(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, k = 1
        // Output: 0
        int n = 2;
        int k = 1;
        int expected = 0;

        int actual = solution.kthGrammar(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, k = 2
        // Output: 1
        int n = 2;
        int k = 2;
        int expected = 1;

        int actual = solution.kthGrammar(n, k);

        assertEquals(expected, actual);
    }
}
