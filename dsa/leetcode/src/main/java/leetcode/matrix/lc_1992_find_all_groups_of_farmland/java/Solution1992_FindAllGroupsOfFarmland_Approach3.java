package leetcode.matrix.lc_1992_find_all_groups_of_farmland.java;

// Problem: Find All Groups of Farmland
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/find-all-groups-of-farmland/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1992 - Find All Groups of Farmland (Medium)
 *
 * You are given a 0-indexed m x n binary matrix land where a 0 represents a hectare of forested land and a
 * 1 represents a hectare of farmland.
 *
 * To keep the land organized, there are designated rectangular areas of hectares that consist entirely of
 * farmland. These rectangular areas are called groups. No two groups are adjacent, meaning farmland in one
 * group is not four-directionally adjacent to another farmland in a different group.
 *
 * land can be represented by a coordinate system where the top left corner of land is (0, 0) and the bottom
 * right corner of land is (m-1, n-1). Find the coordinates of the top left and bottom right corner of each
 * group of farmland. A group of farmland with a top left corner at (r_1, c_1) and a bottom right corner at
 * (r_2, c_2) is represented by the 4-length array [r_1, c_1, r_2, c_2].
 *
 * Return a 2D array containing the 4-length arrays described above for each group of farmland in land. If
 * there are no groups of farmland, return an empty array. You may return the answer in any order.
 *
 * Example 1:
 *
 * Input: land = [[1,0,0],[0,1,1],[0,1,1]]
 * Output: [[0,0,0,0],[1,1,2,2]]
 * Explanation:
 * The first group has a top left corner at land[0][0] and a bottom right corner at land[0][0].
 * The second group has a top left corner at land[1][1] and a bottom right corner at land[2][2].
 *
 * Example 2:
 *
 * Input: land = [[1,1],[1,1]]
 * Output: [[0,0,1,1]]
 * Explanation:
 * The first group has a top left corner at land[0][0] and a bottom right corner at land[1][1].
 *
 * Example 3:
 *
 * Input: land = [[0]]
 * Output: []
 * Explanation:
 * There are no groups of farmland.
 *
 * Constraints:
 *
 * - m == land.length
 *
 * - n == land[i].length
 *
 * - 1 <= m, n <= 300
 *
 * - land consists of only 0's and 1's.
 *
 * - Groups of farmland are rectangular in shape.
 */
public class Solution1992_FindAllGroupsOfFarmland_Approach3 {
    public int[][] findFarmland(int[][] land) {
        int N = land.length, M = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for (int row1 = 0; row1 < N; row1++) {
            for (int col1 = 0; col1 < M; col1++) {
                if (land[row1][col1] == 1) {
                    int x = row1, y = col1;

                    for (x = row1; x < N && land[x][col1] == 1; x++) {
                        for (y = col1; y < M && land[x][y] == 1; y++) {
                            land[x][y] = 0;
                        }
                    }

                    int[] arr = new int[] {row1, col1, x - 1, y - 1};
                    ans.add(arr);
                }
            }
        }
        return ans.stream().toArray(int[][] :: new);
    }
}
