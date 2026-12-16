package leetcode.math_bits.lc_0858_mirror_reflection.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0858_MirrorReflection}.
 * Problem: Mirror Reflection - https://leetcode.com/problems/mirror-reflection/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0858_MirrorReflectionTest {

    private final Solution0858_MirrorReflection solution = new Solution0858_MirrorReflection();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  p = 2, q = 1
        // Output: 2
        int p = 2;
        int q = 1;
        int expected = 2;

        int actual = solution.mirrorReflection(p, q);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  p = 3, q = 1
        // Output: 1
        int p = 3;
        int q = 1;
        int expected = 1;

        int actual = solution.mirrorReflection(p, q);

        assertEquals(expected, actual);
    }
}
