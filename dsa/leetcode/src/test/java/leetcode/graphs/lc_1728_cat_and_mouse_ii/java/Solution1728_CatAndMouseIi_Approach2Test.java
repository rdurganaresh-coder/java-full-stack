package leetcode.graphs.lc_1728_cat_and_mouse_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1728_CatAndMouseIi_Approach2}.
 * Problem: Cat and Mouse II - https://leetcode.com/problems/cat-and-mouse-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1728_CatAndMouseIi_Approach2Test {

    private final Solution1728_CatAndMouseIi_Approach2 solution = new Solution1728_CatAndMouseIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = ["####F","#C...","M...."], catJump = 1, mouseJump = 2
        // Output: true
        String[] grid = new String[]{"####F", "#C...", "M...."};
        int catJump = 1;
        int mouseJump = 2;
        boolean expected = true;

        boolean actual = solution.canMouseWin(grid, catJump, mouseJump);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = ["M.C...F"], catJump = 1, mouseJump = 4
        // Output: true
        String[] grid = new String[]{"M.C...F"};
        int catJump = 1;
        int mouseJump = 4;
        boolean expected = true;

        boolean actual = solution.canMouseWin(grid, catJump, mouseJump);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = ["M.C...F"], catJump = 1, mouseJump = 3
        // Output: false
        String[] grid = new String[]{"M.C...F"};
        int catJump = 1;
        int mouseJump = 3;
        boolean expected = false;

        boolean actual = solution.canMouseWin(grid, catJump, mouseJump);

        assertEquals(expected, actual);
    }
}
