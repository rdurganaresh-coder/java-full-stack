<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2458 — Height of Binary Tree After Subtree Removal Queries

### *Trees & Tries · Array, Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2458** | 🔴 Hard | Array, Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach1.java`](./Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach1.java) · [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach2.java`](./Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach2.java) · [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach3.java`](./Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach3.java) | [Open Problem](https://leetcode.com/problems/height-of-binary-tree-after-subtree-removal-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a **binary tree** with `n` nodes. Each node is assigned a unique value from `1` to `n`. You are also given an array `queries` of size `m`.

You have to perform `m` **independent** queries on the tree where in the `i^th` query you do the following:

  * **Remove** the subtree rooted at the node with the value `queries[i]` from the tree. It is **guaranteed** that `queries[i]` will **not** be equal to the value of the root.



Return _an array_`answer` _of size_`m` _where_`answer[i]`_is the height of the tree after performing the_`i^th` _query_.

**Note** :

  * The queries are independent, so the tree returns to its **initial** state after each query.
  * The height of a tree is the **number of edges in the longest simple path** from the root to some node in the tree.



**Example 1:**

![](./images/lc_2458_height_of_binary_tree_after_subtree_removal_queries_img1.png)
    
    
    **Input:** root = [1,3,4,2,null,6,5,null,null,null,null,null,7], queries = [4]
    **Output:** [2]
    **Explanation:** The diagram above shows the tree after removing the subtree rooted at node with value 4.
    The height of the tree is 2 (The path 1 -> 3 -> 2).
    

**Example 2:**

![](./images/lc_2458_height_of_binary_tree_after_subtree_removal_queries_img2.png)
    
    
    **Input:** root = [5,8,9,2,1,3,7,4,6], queries = [3,2,4,8]
    **Output:** [3,2,3,2]
    **Explanation:** We have the following queries:
    - Removing the subtree rooted at node with value 3. The height of the tree becomes 3 (The path 5 -> 8 -> 2 -> 4).
    - Removing the subtree rooted at node with value 2. The height of the tree becomes 2 (The path 5 -> 8 -> 1).
    - Removing the subtree rooted at node with value 4. The height of the tree becomes 3 (The path 5 -> 8 -> 2 -> 6).
    - Removing the subtree rooted at node with value 8. The height of the tree becomes 2 (The path 5 -> 9 -> 3).
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `2 <= n <= 10^5`
  * `1 <= Node.val <= n`
  * All the values in the tree are **unique**.
  * `m == queries.length`
  * `1 <= m <= min(n, 10^4)`
  * `1 <= queries[i] <= n`
  * `queries[i] != root.val`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach1.java`](./Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Without comments**

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

**Explained step by step**

---

1. Data Structure Setup:

2. Tree Traversal Function:

3. Maximum Height Arrays Construction:

4. Query Processing:

- The solution uses DFS to process the tree and record node information
- For each node, we track:
    - Its depth
    - Left and right boundaries of its subtree in the leaf sequence
    - Heights of leaf nodes
- We build prefix and suffix maximum arrays to quickly find maximum heights
- For each query:
    - We find maximum height outside the queried node\'s subtree
    - Compare with (depth-1) to get the final result

---

_Explanation source: [original post](https://leetcode.com/problems/height-of-binary-tree-after-subtree-removal-queries/solutions/5968836/)_

```java
import java.util.*;

public class Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach1 {

    // Array to store the maximum height of the tree after removing each node
    static final int[] maxHeightAfterRemoval = new int[100001];

    int currentMaxHeight = 0;

    public int[] treeQueries(TreeNode root, int[] queries) {
        traverseLeftToRight(root, 0);
        currentMaxHeight = 0; // Reset for the second traversal
        traverseRightToLeft(root, 0);

        // Process queries and build the result array
        int queryCount = queries.length;
        int[] queryResults = new int[queryCount];
        for (int i = 0; i < queryCount; i++) {
            queryResults[i] = maxHeightAfterRemoval[queries[i]];
        }

        return queryResults;
    }

    private void traverseLeftToRight(TreeNode node, int currentHeight) {
        if (node == null) return;

        // Store the maximum height if this node were removed
        maxHeightAfterRemoval[node.val] = currentMaxHeight;

        // Update the current maximum height
        currentMaxHeight = Math.max(currentMaxHeight, currentHeight);

        // Traverse left subtree first, then right
        traverseLeftToRight(node.left, currentHeight + 1);
        traverseLeftToRight(node.right, currentHeight + 1);
    }

    private void traverseRightToLeft(TreeNode node, int currentHeight) {
        if (node == null) return;

        // Update the maximum height if this node were removed
        maxHeightAfterRemoval[node.val] = Math.max(
            maxHeightAfterRemoval[node.val],
            currentMaxHeight
        );

        // Update the current maximum height
        currentMaxHeight = Math.max(currentHeight, currentMaxHeight);

        // Traverse right subtree first, then left
        traverseRightToLeft(node.right, currentHeight + 1);
        traverseRightToLeft(node.left, currentHeight + 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach2.java`](./Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach2.java)

```java
import java.util.*;

public class Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach2 {

    public int[] treeQueries(TreeNode root, int[] queries) {
        Map<Integer, Integer> resultMap = new HashMap<>();
        Map<TreeNode, Integer> heightCache = new HashMap<>();

        // Run DFS to fill resultMap with maximum heights after each query
        dfs(root, 0, 0, resultMap, heightCache);

        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            result[i] = resultMap.get(queries[i]);
        }
        return result;
    }

    // Function to calculate the height of the tree
    private int height(TreeNode node, Map<TreeNode, Integer> heightCache) {
        if (node == null) {
            return -1;
        }

        // Return cached height if already calculated
        if (heightCache.containsKey(node)) {
            return heightCache.get(node);
        }

        int h =
            1 +
            Math.max(
                height(node.left, heightCache),
                height(node.right, heightCache)
            );
        heightCache.put(node, h);
        return h;
    }

    // DFS to precompute the maximum values after removing the subtree
    private void dfs(
        TreeNode node,
        int depth,
        int maxVal,
        Map<Integer, Integer> resultMap,
        Map<TreeNode, Integer> heightCache
    ) {
        if (node == null) {
            return;
        }

        resultMap.put(node.val, maxVal);

        // Traverse left and right subtrees while updating max values
        dfs(
            node.left,
            depth + 1,
            Math.max(maxVal, depth + 1 + height(node.right, heightCache)),
            resultMap,
            heightCache
        );
        dfs(
            node.right,
            depth + 1,
            Math.max(maxVal, depth + 1 + height(node.left, heightCache)),
            resultMap,
            heightCache
        );
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach3.java`](./Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach3.java)

```java
import java.util.*;

public class Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach3 {

    public int[] treeQueries(TreeNode root, int[] queries) {
        // Map to store the index of each node value
        Map<Integer, Integer> nodeIndexMap = new HashMap<>();

        // Map to store the number of nodes in subtree for each node
        Map<Integer, Integer> subtreeSize = new HashMap<>();

        // Lists to store node depths and maximum depths from left and right
        List<Integer> nodeDepths = new ArrayList<>();
        List<Integer> maxDepthFromLeft = new ArrayList<>();
        List<Integer> maxDepthFromRight = new ArrayList<>();

        // Perform DFS to populate nodeIndexMap and nodeDepths
        dfs(root, 0, nodeIndexMap, nodeDepths);

        int totalNodes = nodeDepths.size();

        // Calculate subtree sizes
        calculateSubtreeSize(root, subtreeSize);

        // Calculate maximum depths from left and right
        maxDepthFromLeft.add(nodeDepths.get(0));
        maxDepthFromRight.add(nodeDepths.get(totalNodes - 1));

        for (int i = 1; i < totalNodes; i++) {
            maxDepthFromLeft.add(
                Math.max(maxDepthFromLeft.get(i - 1), nodeDepths.get(i))
            );
            maxDepthFromRight.add(
                Math.max(
                    maxDepthFromRight.get(i - 1),
                    nodeDepths.get(totalNodes - i - 1)
                )
            );
        }
        Collections.reverse(maxDepthFromRight);

        // Process queries
        int[] results = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int queryNode = queries[i];
            int startIndex = nodeIndexMap.get(queryNode) - 1;
            int endIndex = startIndex + 1 + subtreeSize.get(queryNode);

            int maxDepth = maxDepthFromLeft.get(startIndex);
            if (endIndex < totalNodes) {
                maxDepth = Math.max(maxDepth, maxDepthFromRight.get(endIndex));
            }

            results[i] = maxDepth;
        }

        return results;
    }

    // Depth-first search to populate nodeIndexMap and nodeDepths
    private void dfs(
        TreeNode root,
        int depth,
        Map<Integer, Integer> nodeIndexMap,
        List<Integer> nodeDepths
    ) {
        if (root == null) return;

        nodeIndexMap.put(root.val, nodeDepths.size());
        nodeDepths.add(depth);

        dfs(root.left, depth + 1, nodeIndexMap, nodeDepths);
        dfs(root.right, depth + 1, nodeIndexMap, nodeDepths);
    }

    // Calculate the size of subtree for each node
    private int calculateSubtreeSize(
        TreeNode root,
        Map<Integer, Integer> subtreeSize
    ) {
        if (root == null) return 0;

        int leftSize = calculateSubtreeSize(root.left, subtreeSize);
        int rightSize = calculateSubtreeSize(root.right, subtreeSize);

        int totalSize = leftSize + rightSize + 1;
        subtreeSize.put(root.val, totalSize);

        return totalSize;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2458_height_of_binary_tree_after_subtree_removal_queries/java/Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach1Test.java)
- [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2458_height_of_binary_tree_after_subtree_removal_queries/java/Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach2Test.java)
- [`Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2458_height_of_binary_tree_after_subtree_removal_queries/java/Solution2458_HeightOfBinaryTreeAfterSubtreeRemovalQueries_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
