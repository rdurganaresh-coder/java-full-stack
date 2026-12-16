package leetcode.trees.lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level.java;

// Problem: Minimum Number of Operations to Sort a Binary Tree by Level
// Approach 3/3: Graph-based Approach Cycle count 
// Source: https://leetcode.com/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2471 - Minimum Number of Operations to Sort a Binary Tree by Level (Medium)
 *
 * You are given the root of a binary tree with unique values.
 *
 * In one operation, you can choose any two nodes at the same level and swap their values.
 *
 * Return the minimum number of operations needed to make the values at each level sorted in a strictly
 * increasing order.
 *
 * The level of a node is the number of edges along the path between it and the root node.
 *
 * Example 1:
 *
 * Input: root = [1,4,3,7,6,8,5,null,null,null,null,9,null,10]
 * Output: 3
 * Explanation:
 * - Swap 4 and 3. The 2^nd level becomes [3,4].
 * - Swap 7 and 5. The 3^rd level becomes [5,6,8,7].
 * - Swap 8 and 7. The 3^rd level becomes [5,6,7,8].
 * We used 3 operations so return 3.
 * It can be proven that 3 is the minimum number of operations needed.
 *
 * Example 2:
 *
 * Input: root = [1,3,2,7,6,5,4]
 * Output: 3
 * Explanation:
 * - Swap 3 and 2. The 2^nd level becomes [2,3].
 * - Swap 7 and 4. The 3^rd level becomes [4,6,5,7].
 * - Swap 6 and 5. The 3^rd level becomes [4,5,6,7].
 * We used 3 operations so return 3.
 * It can be proven that 3 is the minimum number of operations needed.
 *
 * Example 3:
 *
 * Input: root = [1,2,3,4,5,6]
 * Output: 0
 * Explanation: Each level is already sorted in increasing order so return 0.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^5].
 *
 * - 1 <= Node.val <= 10^5
 *
 * - All the values of the tree are unique.
 */
public class Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3 {
    public int minSwapsToSort(int[] arr) {
        int n = arr.length;
        int[][] indexedArr = new int[n][2];
        for (int i = 0; i < n; i++) {
            indexedArr[i][0] = arr[i];
            indexedArr[i][1] = i;
        }
        Arrays.sort(indexedArr, (a, b) -> Integer.compare(a[0], b[0]));
        boolean[] visited = new boolean[n];
        int swaps = 0;

        for (int i = 0; i < n; i++) {
            if (visited[i] || indexedArr[i][1] == i) {
                continue;
            }

            int cycleSize = 0;
            int j = i;
            while (!visited[j]) {
                visited[j] = true;
                j = indexedArr[j][1];
                cycleSize++;
            }

            if (cycleSize > 1) {
                swaps += cycleSize - 1;
            }
        }

        return swaps;
    }

    public int minimumOperations(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int operations = 0;

        while (!q.isEmpty()) {
            int levelSize = q.size();
            int[] level = new int[levelSize];
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = q.poll();
                level[i] = node.val;

                if (node.left != null) q.add(node.left);
                if (node.right != null) q.add(node.right);
            }
            operations += minSwapsToSort(level);
        }

        return operations;
    }
}
