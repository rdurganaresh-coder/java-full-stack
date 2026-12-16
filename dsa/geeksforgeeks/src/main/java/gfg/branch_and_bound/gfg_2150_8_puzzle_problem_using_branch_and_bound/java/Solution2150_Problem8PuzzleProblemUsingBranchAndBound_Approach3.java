package gfg.branch_and_bound.gfg_2150_8_puzzle_problem_using_branch_and_bound.java;

// Problem: 8 Puzzle Problem Using Branch And Bound
// Source: https://www.geeksforgeeks.org/8-puzzle-problem-using-branch-and-bound/

// Import necessary libraries
import java.util.*;

/**
 * Given a 3x3 board with 8 tiles (each numbered from 1 to 8) and one empty space, the objective is to
 * place the numbers to match the final configuration using the empty space. We can slide four adjacent
 * tiles (left, right, above, and below) into the empty space.
 * Table of Content
 * [Naive Approach] Using DFS - O(n!) Time and O(n!) Space
 * [Naive Approach] Using BFS - O(n!) Time and O(n!) Space
 * [Expected Approach] Using Branch and Bound -  O(n^2 * n!) Time and O(n^2) Space
 */
public class Solution2150_Problem8PuzzleProblemUsingBranchAndBound_Approach3 {
    // State space tree node
    static class Node {
        Node parent;
        int[][] mat;
        int x, y;
        int cost;
        int level;

        Node(int[][] mat, int x, int y, int level, Node parent) {
            this.mat = new int[3][3];
            for (int i = 0; i < 3; i++)
                System.arraycopy(mat[i], 0, this.mat[i], 0, 3);

            this.x = x;
            this.y = y;
            this.level = level;
            this.parent = parent;
            this.cost = Integer.MAX_VALUE;
        }
    }

    // Function to print N x N matrix
    static void printMatrix(int[][] mat) {
        for (int[] row : mat) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    // Bottom, left, top, right movement
    static int[] row = {1, 0, -1, 0};
    static int[] col = {0, -1, 0, 1};

    // Function to calculate misplaced tiles
    static int calculateCost(int[][] initial, int[][] goal) {
        int count = 0;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (initial[i][j] != 0 && initial[i][j] != goal[i][j])
                    count++;
        return count;
    }

    // Function to check if coordinates are valid
    static boolean isSafe(int x, int y) {
        return (x >= 0 && x < 3 && y >= 0 && y < 3);
    }

    // Print path from root node to destination node
    static void printPath(Node root) {
        if (root == null)
            return;
        printPath(root.parent);
        printMatrix(root.mat);
        System.out.println();
    }

    // Custom comparator for priority queue
    static class Comp implements Comparator<Node> {
        public int compare(Node lhs, Node rhs) {
            return (lhs.cost + lhs.level) - (rhs.cost + rhs.level);
        }
    }

    // Function to solve the 8-puzzle using Branch and Bound
    static void solve(int[][] initial, int x, int y, int[][] goal) {
        PriorityQueue<Node> pq = new PriorityQueue<>(new Comp());
        Node root = new Node(initial, x, y, 0, null);
        root.cost = calculateCost(initial, goal);
        pq.add(root);

        while (!pq.isEmpty()) {
            Node min = pq.poll();

            // If final state is reached, print the solution path
            if (min.cost == 0) {
                printPath(min);
                return;
            }

            // Generate all possible child nodes
            for (int i = 0; i < 4; i++) {
                int newX = min.x + row[i], newY = min.y + col[i];
                if (isSafe(newX, newY)) {
                    int[][] newMat = new int[3][3];
                    for (int j = 0; j < 3; j++)
                        System.arraycopy(min.mat[j], 0, newMat[j], 0, 3);

                    // Swap blank tile
                    newMat[min.x][min.y] = newMat[newX][newY];
                    newMat[newX][newY] = 0;

                    Node child = new Node(newMat, newX, newY, min.level + 1, min);
                    child.cost = calculateCost(child.mat, goal);
                    pq.add(child);
                }
            }
        }
    }

    // Driver Code
    public static void main(String[] args) {
        // Initial configuration
        int[][] initial = {
            {1, 0, 2},
            {3, 4, 5},
            {6, 7, 8}
        };

        // Solvable Final configuration
        int[][] goal = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8}
        };

        // Blank tile coordinates in initial configuration
        int x = 0, y = 1;

        solve(initial, x, y, goal);
    }
}
