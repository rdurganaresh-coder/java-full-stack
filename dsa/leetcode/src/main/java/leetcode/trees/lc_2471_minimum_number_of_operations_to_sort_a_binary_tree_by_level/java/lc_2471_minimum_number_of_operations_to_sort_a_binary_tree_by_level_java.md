<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2471 — Minimum Number of Operations to Sort a Binary Tree by Level

### *Trees & Tries · Tree, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2471** | 🟡 Medium | Tree, Breadth-First Search, Binary Tree | [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1.java`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1.java) · [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2.java`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2.java) · [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3.java`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree with **unique values**.

In one operation, you can choose any two nodes **at the same level** and swap their values.

Return _the minimum number of operations needed to make the values at each level sorted in a**strictly increasing order**_.

The **level** of a node is the number of edges along the path between it and the root node _._

**Example 1:**

![](./images/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level_img1.png)
    
    
    **Input:** root = [1,4,3,7,6,8,5,null,null,null,null,9,null,10]
    **Output:** 3
    **Explanation:**
    - Swap 4 and 3. The 2^nd level becomes [3,4].
    - Swap 7 and 5. The 3^rd level becomes [5,6,8,7].
    - Swap 8 and 7. The 3^rd level becomes [5,6,7,8].
    We used 3 operations so return 3.
    It can be proven that 3 is the minimum number of operations needed.
    

**Example 2:**

![](./images/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level_img2.png)
    
    
    **Input:** root = [1,3,2,7,6,5,4]
    **Output:** 3
    **Explanation:**
    - Swap 3 and 2. The 2^nd level becomes [2,3].
    - Swap 7 and 4. The 3^rd level becomes [4,6,5,7].
    - Swap 6 and 5. The 3^rd level becomes [4,5,6,7].
    We used 3 operations so return 3.
    It can be proven that 3 is the minimum number of operations needed.
    

**Example 3:**

![](./images/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level_img3.png)
    
    
    **Input:** root = [1,2,3,4,5,6]
    **Output:** 0
    **Explanation:** Each level is already sorted in increasing order so return 0.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`
  * All the values of the tree are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1.java`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1.java)

```java
import java.util.*;

public class Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1 {

    public int minimumOperations(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int totalSwaps = 0;

        // Process tree level by level using BFS
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            int[] levelValues = new int[levelSize];

            // Store values of current level and add children to queue
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                levelValues[i] = node.val;

                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }

            // Add minimum swaps needed for current level
            totalSwaps += getMinSwaps(levelValues);
        }
        return totalSwaps;
    }

    // Calculate minimum swaps needed to sort an array
    private int getMinSwaps(int[] original) {
        int swaps = 0;
        int[] target = original.clone();
        Arrays.sort(target);

        // Map to track current positions of values
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < original.length; i++) {
            pos.put(original[i], i);
        }

        // For each position, swap until correct value is placed
        for (int i = 0; i < original.length; i++) {
            if (original[i] != target[i]) {
                swaps++;

                // Update position of swapped values
                int curPos = pos.get(target[i]);
                pos.put(original[i], curPos);
                original[curPos] = original[i];
            }
        }
        return swaps;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2.java`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2.java)

```java
import java.util.*;

public class Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2 {

    // Constants for bit manipulation
    final int SHIFT = 20;
    final int MASK = 0xFFFFF;

    public int minimumOperations(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList();
        queue.add(root);
        int swaps = 0;

        // Process tree level by level using BFS
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            long[] nodes = new long[levelSize];

            // Store node values with encoded positions
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                // Encode value and index: high 20 bits = value, low 20 bits = index
                nodes[i] = ((long) node.val << SHIFT) + i;

                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }

            // Sort nodes by their values (high 20 bits)
            Arrays.sort(nodes);

            // Count swaps needed to match indices with original positions
            for (int i = 0; i < levelSize; i++) {
                int origPos = (int) (nodes[i] & MASK);
                if (origPos != i) {
                    // Swap nodes and decrement i to recheck current position
                    long temp = nodes[i];
                    nodes[i--] = nodes[origPos];
                    nodes[origPos] = temp;
                    swaps++;
                }
            }
        }
        return swaps;
    }
}
```

### 💡 Approach 3: Graph-based Approach Cycle count  — [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3.java`](./Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3.java)

#### 📝 Explanation

**Intuition 💡**

The task is to make the values at each level of a binary tree sorted in strictly increasing order by performing the minimum number of operations, where in each operation, we can swap any two nodes that are at the same level.

At a high level, we can solve this by:
1. **Performing a level-order traversal** to gather the node values at each level.
2. **Sorting** these values at each level while tracking their original indices.
3. **Detecting the minimum number of swaps** needed to rearrange the node values in sorted order.

The key observation here is that sorting the values can be reduced to counting the number of **cycles** in the permutation of values, and the minimum number of swaps needed to fix each cycle is `cycle size - 1`.

---

**Approach 🚀**

**1. **Level-Order Traversal 🌲**

   - We traverse the binary tree level by level using **BFS (Breadth-First Search)**.
   - At each level, we gather all the node values into a list for sorting.
   - This ensures that all nodes at a given depth are processed together.
   - The BFS ensures that we explore each node once, allowing us to collect node values at each level efficiently.

**2. **Sorting the Values at Each Level 🔄**

   - Once we have all the values of nodes at a level, we need to sort them.
   - To minimize the swaps, we must track the positions of the values after sorting, so we can figure out where each element originally belonged.
   - We can achieve this by storing each node’s value along with its original index and then sorting this list by the node values.
   - After sorting, the original indices tell us where the values should move to.

**3. **Cycle Detection to Find Minimum Swaps 🔍**

   - To compute the minimum number of swaps, we must identify **cycles** in the index mapping:
     - If a node is already in the correct position or has already been visited, we skip it.
     - If a node is out of place, it belongs to a cycle where it needs to be swapped into its correct position.
     - For a cycle of size `k`, the minimum number of swaps required is `k - 1`.
   - We can track visited nodes using a `visited` array and process each cycle individually.

**4. **Total Swaps for All Levels ➕**

   - Once we calculate the number of swaps for each level, we sum them up to get the total minimum operations required for the entire tree.

---

**Complexity 📊**

- **Time Complexity**:
  - **Tree Traversal**: `O(n)`, where `n` is the total number of nodes in the tree. Every node is processed once during the BFS.
  - **Sorting Each Level**: Sorting at each level requires `O(k log k)` time, where `k` is the number of nodes at that level.
  - Overall, the time complexity is dominated by the sorting operations. Since the total number of nodes across all levels is `n`, the overall time complexity is **`O(n log n)`**.

- **Space Complexity**:
  - We store the values and their indices for each level, so the space complexity for storing node values at a level is `O(k)`, where `k` is the number of nodes at that level.
  - The BFS queue also uses `O(n)` space, as it holds nodes at all levels.
  - Hence, the total space complexity is **`O(n)`**.

---

**Code 🧑‍💻**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/solutions/6175754/)_

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level/java/Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach1Test.java)
- [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level/java/Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach2Test.java)
- [`Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2471_minimum_number_of_operations_to_sort_a_binary_tree_by_level/java/Solution2471_MinimumNumberOfOperationsToSortABinaryTreeByLevel_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
