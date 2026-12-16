package leetcode.graphs.lc_1728_cat_and_mouse_ii.java;

// Problem: Cat and Mouse II
// Approach 2/3: Java - 7ms - Beat 100% - Build (or not build) reused Graph - Topological Sort - Path Compression
// Source: https://leetcode.com/problems/cat-and-mouse-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1728 - Cat and Mouse II (Hard)
 *
 * A game is played by a cat and a mouse named Cat and Mouse.
 *
 * The environment is represented by a grid of size rows x cols, where each element is a wall, floor, player
 * (Cat, Mouse), or food.
 *
 * - Players are represented by the characters 'C'(Cat),'M'(Mouse).
 *
 * - Floors are represented by the character '.' and can be walked on.
 *
 * - Walls are represented by the character '#' and cannot be walked on.
 *
 * - Food is represented by the character 'F' and can be walked on.
 *
 * - There is only one of each character 'C', 'M', and 'F' in grid.
 *
 * Mouse and Cat play according to the following rules:
 *
 * - Mouse moves first, then they take turns to move.
 *
 * - During each turn, Cat and Mouse can jump in one of the four directions (left, right, up, down). They
 * cannot jump over the wall nor outside of the grid.
 *
 * - catJump, mouseJump are the maximum lengths Cat and Mouse can jump at a time, respectively. Cat and
 * Mouse can jump less than the maximum length.
 *
 * - Staying in the same position is allowed.
 *
 * - Mouse can jump over Cat.
 *
 * The game can end in 4 ways:
 *
 * - If Cat occupies the same position as Mouse, Cat wins.
 *
 * - If Cat reaches the food first, Cat wins.
 *
 * - If Mouse reaches the food first, Mouse wins.
 *
 * - If Mouse cannot get to the food within 1000 turns, Cat wins.
 *
 * Given a rows x cols matrix grid and two integers catJump and mouseJump, return true if Mouse can win the
 * game if both Cat and Mouse play optimally, otherwise return false.
 *
 * Example 1:
 *
 * Input: grid = ["####F","#C...","M...."], catJump = 1, mouseJump = 2
 * Output: true
 * Explanation: Cat cannot catch Mouse on its turn nor can it get the food before Mouse.
 *
 * Example 2:
 *
 * Input: grid = ["M.C...F"], catJump = 1, mouseJump = 4
 * Output: true
 *
 * Example 3:
 *
 * Input: grid = ["M.C...F"], catJump = 1, mouseJump = 3
 * Output: false
 *
 * Constraints:
 *
 * - rows == grid.length
 *
 * - cols = grid[i].length
 *
 * - 1 <= rows, cols <= 8
 *
 * - grid[i][j] consist only of characters 'C', 'M', 'F', '.', and '#'.
 *
 * - There is only one of each character 'C', 'M', and 'F' in grid.
 *
 * - 1 <= catJump, mouseJump <= 8
 */
public class Solution1728_CatAndMouseIi_Approach2 {
    private static final int[] X = new int[] {1, 0, -1, 0};
    private static final int[] Y = new int[] {0, -1, 0, 1};
    private static final int MOUSE = -1;
    private int m, n, len, size, foodIdx;
    private int[] color, children;
    private List<Integer>[] parents;
    public boolean canMouseWin(String[] grid, int catJump, int mouseJump) {
        m = grid.length; n = grid[0].length(); len = m * n; size = len * len;
        int mRow = 0, mCol = 0, cRow = 0, cCol = 0, fRow = 0, fCol = 0;
        color = new int[size << 1];
        char[][] gr = new char[m][n];
        for (int i = 0; i < m; ++i) {
            var g = grid[i].toCharArray();
            gr[i] = g;
            for(int j = 0; j < n; ++j) {
                char val = g[j];
                if (val == 'M') {
                    mRow = i;
                    mCol = j;
                } else if (val == 'C') {
                    cRow = i;
                    cCol = j;
                } else if (val == 'F') {
                    fRow = i;
                    fCol = j;
                }
            }
        }
        parents = new List[len << 1];
        children = new int[len << 1];
        for (int r = 0; r < m; ++r) { // initialization of graph
            for (int c = 0; c < n; ++c) {
                if (gr[r][c] == '#') continue;
                int idx = r * n + c;
                for (int t = 0; t < 2; ++t) { // type - 0 : mouse, 1 : cat
                    int id = idx + t * len;
                    parents[id] = new ArrayList<Integer>();
                    int jump = t == 0 ? mouseJump : catJump;
                    for (int i = 0; i < 4; ++i) {
                        int x = X[i], y = Y[i];
                        for (int j = 1; j <= jump ; ++j) {
                            int nr = r + x * j, nc = c + y * j;
                            if (!valid(nr, nc, gr)) break;
                            int base = nr * n + nc;
                            ++children[base + t * len]; // mouse's child is mouse, cat's child is cat
                            parents[id].add(base);
                        }
                    }
                    ++children[id];
                    parents[id].add(idx);
                }
            }
        }
        foodIdx = fRow * n + fCol;
        for (int r = 0; r < m; ++r) { // dfs all known-state nodes
            for (int c = 0; c < n; ++c) {
                char ch = gr[r][c];
                if (ch == '#' || ch == 'F') continue; // mouse and cat can not both have food
                dfs(foodIdx, r * n + c, 1);
            }
        }
        return color[(mRow * n + mCol) * len + cRow * n + cCol] == MOUSE;
    }
    private void dfs(int mIdx, int cIdx, int k) { // find all nodes that can be won by mouse, then the rest are cat's win.
        int i = mIdx * len + cIdx + k * size;
        if (color[i] == MOUSE || mIdx == cIdx || cIdx == foodIdx) return; // state-known node, mouse get caught or cat has the food
        color[i] = MOUSE;
        int k2 = 1 - k, target = k2 == 0 ? mIdx : cIdx + len;
        for (var parentIdx : parents[target]) {
            if (k2 == 0) dfs(parentIdx, cIdx, k2);
            else if (++color[mIdx * len + parentIdx + size] == children[parentIdx + len]) dfs(mIdx, parentIdx, 1);
        }
    }
    private boolean valid(int r, int c, char[][] grid) { 
        return r > -1 && r < m && c > -1 && c < n && grid[r][c] != '#';  // should not outside or hit wall
    }
}
