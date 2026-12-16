package leetcode.dp.lc_1659_maximize_grid_happiness.java;

// Problem: Maximize Grid Happiness
// Approach 2/3: Java solution
// Source: https://leetcode.com/problems/maximize-grid-happiness/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1659 - Maximize Grid Happiness (Hard)
 *
 * You are given four integers, m, n, introvertsCount, and extrovertsCount. You have an m x n grid, and
 * there are two types of people: introverts and extroverts. There are introvertsCount introverts and
 * extrovertsCount extroverts.
 *
 * You should decide how many people you want to live in the grid and assign each of them one grid cell.
 * Note that you do not have to have all the people living in the grid.
 *
 * The happiness of each person is calculated as follows:
 *
 * - Introverts start with 120 happiness and lose 30 happiness for each neighbor (introvert or extrovert).
 *
 * - Extroverts start with 40 happiness and gain 20 happiness for each neighbor (introvert or extrovert).
 *
 * Neighbors live in the directly adjacent cells north, east, south, and west of a person's cell.
 *
 * The grid happiness is the sum of each person's happiness. Return the maximum possible grid happiness.
 *
 * Example 1:
 *
 * Input: m = 2, n = 3, introvertsCount = 1, extrovertsCount = 2
 * Output: 240
 * Explanation: Assume the grid is 1-indexed with coordinates (row, column).
 * We can put the introvert in cell (1,1) and put the extroverts in cells (1,3) and (2,3).
 * - Introvert at (1,1) happiness: 120 (starting happiness) - (0 * 30) (0 neighbors) = 120
 * - Extrovert at (1,3) happiness: 40 (starting happiness) + (1 * 20) (1 neighbor) = 60
 * - Extrovert at (2,3) happiness: 40 (starting happiness) + (1 * 20) (1 neighbor) = 60
 * The grid happiness is 120 + 60 + 60 = 240.
 * The above figure shows the grid in this example with each person's happiness. The introvert stays in the
 * light green cell while the extroverts live on the light purple cells.
 *
 * Example 2:
 *
 * Input: m = 3, n = 1, introvertsCount = 2, extrovertsCount = 1
 * Output: 260
 * Explanation: Place the two introverts in (1,1) and (3,1) and the extrovert at (2,1).
 * - Introvert at (1,1) happiness: 120 (starting happiness) - (1 * 30) (1 neighbor) = 90
 * - Extrovert at (2,1) happiness: 40 (starting happiness) + (2 * 20) (2 neighbors) = 80
 * - Introvert at (3,1) happiness: 120 (starting happiness) - (1 * 30) (1 neighbor) = 90
 * The grid happiness is 90 + 80 + 90 = 260.
 *
 * Example 3:
 *
 * Input: m = 2, n = 2, introvertsCount = 4, extrovertsCount = 0
 * Output: 240
 *
 * Constraints:
 *
 * - 1 <= m, n <= 5
 *
 * - 0 <= introvertsCount, extrovertsCount <= min(m * n, 6)
 */
public class Solution1659_MaximizeGridHappiness_Approach2 {

    int m, n;
    Map<String, Integer> memo = new HashMap<>();
    List<int[]> masks = new ArrayList<>();
    List<Integer> maskIntro = new ArrayList<>();
    List<Integer> maskExtro = new ArrayList<>();
    List<Integer> innerScore = new ArrayList<>();

    public int getMaxGridHappiness(int m, int n, int introvertsCount, int extrovertsCount) {
        this.m = m;
        this.n = n;

        int maxMask = (int) Math.pow(3, n);

        // Precompute all row masks
        for (int mask = 0; mask < maxMask; mask++) {
            int[] cells = decode(mask);
            masks.add(cells);

            int intro = 0, extro = 0;
            int score = 0;

            for (int i = 0; i < n; i++) {
                if (cells[i] == 1) {
                    intro++;
                    score += 120;
                }
                if (cells[i] == 2) {
                    extro++;
                    score += 40;
                }

                if (i > 0) {
                    score += interaction(cells[i], cells[i - 1]);
                }
            }

            maskIntro.add(intro);
            maskExtro.add(extro);
            innerScore.add(score);
        }

        return dfs(0, 0, introvertsCount, extrovertsCount);
    }

    private int dfs(int row, int prevMask, int introLeft, int extroLeft) {
        if (row == m) return 0;

        String key = row + "," + prevMask + "," + introLeft + "," + extroLeft;
        if (memo.containsKey(key)) return memo.get(key);

        int res = 0;

        for (int mask = 0; mask < masks.size(); mask++) {
            if (maskIntro.get(mask) > introLeft || maskExtro.get(mask) > extroLeft)
                continue;

            int score = innerScore.get(mask);
            score += crossScore(prevMask, mask);

            res = Math.max(res,
                    score + dfs(row + 1,
                            mask,
                            introLeft - maskIntro.get(mask),
                            extroLeft - maskExtro.get(mask)));
        }

        memo.put(key, res);
        return res;
    }

    private int crossScore(int prevMask, int curMask) {
        int[] prev = decode(prevMask);
        int[] cur = masks.get(curMask);

        int score = 0;
        for (int i = 0; i < n; i++) {
            score += interaction(prev[i], cur[i]);
        }
        return score;
    }

    private int interaction(int a, int b) {
        if (a == 0 || b == 0) return 0;

        if (a == 1 && b == 1) return -60;
        if (a == 1 && b == 2) return -10;
        if (a == 2 && b == 1) return -10;
        if (a == 2 && b == 2) return 40;

        return 0;
    }

    private int[] decode(int mask) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = mask % 3;
            mask /= 3;
        }
        return arr;
    }
}
