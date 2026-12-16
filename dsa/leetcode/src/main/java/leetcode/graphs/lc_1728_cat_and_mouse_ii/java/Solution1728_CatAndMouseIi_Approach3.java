package leetcode.graphs.lc_1728_cat_and_mouse_ii.java;

// Problem: Cat and Mouse II
// Approach 3/3: Runtime 11 ms | Beats 100.00%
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
public class Solution1728_CatAndMouseIi_Approach3 {
    // Constants to indicate whose turn it is
    private final int MOUSE_TURN = 0, CAT_TURN = 1;
    
    // Arrays to store the positions of mouse, food, and cat
    int mouse[] = new int[2], food[] = new int[2], cat[] = new int[2];
    int rows, cols; // Variables to store the number of rows and columns in the grid
    char grid[][]; // 2D array to store the grid
    
    // Graph representation for the moves of mouse and cat
    List<Integer[]> graph[][][];
    // DP array to store the results of subproblems
    int dp[][][][][];

    // Main method to determine if the mouse can win
    public boolean canMouseWin(String[] grid0, int catJump, int mouseJump) {
        rows = grid0.length; // Get the number of rows in the grid
        cols = grid0[0].length(); // Get the number of columns in the grid
        grid = new char[rows][cols]; // Initialize the grid
        
        // Populate the grid and find the initial positions of cat, mouse, and food
        for (int i = 0; i < rows; i++) {
            grid[i] = grid0[i].toCharArray(); // Convert each row from String to char array
        }

        // Find positions of cat, mouse, and food in the grid
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 'C') {
                    cat = new int[] { i, j }; // Store the position of the cat
                }
                if (grid[i][j] == 'M') {
                    mouse = new int[] { i, j }; // Store the position of the mouse
                }
                if (grid[i][j] == 'F') {
                    food = new int[] { i, j }; // Store the position of the food
                }
            }
        }

        // Build the graph for mouse and cat moves
        graph = new List[2][rows][cols]; // Initialize the graph array
        graph[0] = buildGraph(mouseJump); // Build the graph for mouse moves
        graph[1] = buildGraph(catJump); // Build the graph for cat moves

        // Initialize the DP array
        dp = new int[2][rows][cols][rows][cols];
        // Run DFS for each cell in the grid to populate the DP array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                char c = grid[i][j];
                if (c == '#' || c == 'F') // Skip walls and food cells
                    continue;
                dfs(new int[] { i, j }, food, CAT_TURN); // Run DFS for each cell
            }
        }

        // Check the initial state to see if the mouse can win
        return dp[MOUSE_TURN][mouse[0]][mouse[1]][cat[0]][cat[1]] < 0;
    }

    // DFS method to explore the game state and determine the outcome
    void dfs(int[] p1, int[] p2, int turn) {
        // Base case: If p1 and p2 are the same position, return
        if (p1[0] == p2[0] && p1[1] == p2[1])
            return;
        // Determine whose turn it is
        int p[] = turn == MOUSE_TURN ? p2 : p1;
        // Base case: If p reaches the food, return
        if (p[0] == food[0] && p[1] == food[1])
            return;
        // Check if the result is already computed
        if (dp[turn][p1[0]][p1[1]][p2[0]][p2[1]] < 0)
            return;
        // Mark the current state as visited
        dp[turn][p1[0]][p1[1]][p2[0]][p2[1]] = -1;
        // Toggle the turn
        turn ^= 1; // Toggle between mouse turn and cat turn
        // Explore all possible moves for the current player
        for (Integer[] u : graph[turn][p2[0]][p2[1]]) {
            if (turn == MOUSE_TURN) {
                dfs(new int[] { u[0], u[1] }, p1, turn); // Move mouse
            } else if (++dp[turn][u[0]][u[1]][p1[0]][p1[1]] == graph[turn][u[0]][u[1]].size()) {
                dfs(new int[] { u[0], u[1] }, p1, turn); // Move cat
            }
        }
    }

    // Build the graph for the moves of mouse and cat
    List<Integer[]>[][] buildGraph(int jump) {
        // Define the four possible directions for movement
        int[][] dirs = { { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };
        // Initialize the graph
        List<Integer[]>[][] g = new List[rows][cols];
        // Populate the graph with possible moves
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                List<Integer[]> adj = new ArrayList<>(); // List of adjacent positions
                g[i][j] = adj;
                if (grid[i][j] == '#')
                    continue; // Skip walls
                adj.add(new Integer[] { i, j }); // Add the current position
                // Explore all possible moves based on the jump distance
                for (int[] direction : dirs) {
                    for (int step = 1; step <= jump; step++) {
                        int x = i + direction[0] * step, y = j + direction[1] * step;
                        if (x < 0 || x >= rows || y < 0 || y >= cols || grid[x][y] == '#')
                            break; // Stop if out of bounds or hitting a wall
                        adj.add(new Integer[] { x, y }); // Add the new position
                    }
                }
            }
        }
        return g; // Return the built graph
    }
}
