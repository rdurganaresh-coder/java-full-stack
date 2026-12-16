<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #987 — Vertical Order Traversal of a Binary Tree

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Sorting, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#987** | 🔴 Hard | Hash Table, Tree, Depth-First Search, Breadth-First Search, Sorting, Binary Tree | [`Solution0987_VerticalOrderTraversalOfABinaryTree.java`](./Solution0987_VerticalOrderTraversalOfABinaryTree.java) | [Open Problem](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, calculate the **vertical order traversal** of the binary tree.

For each node at position `(row, col)`, its left and right children will be at positions `(row + 1, col - 1)` and `(row + 1, col + 1)` respectively. The root of the tree is at `(0, 0)`.

The **vertical order traversal** of a binary tree is a list of top-to-bottom orderings for each column index starting from the leftmost column and ending on the rightmost column. There may be multiple nodes in the same row and same column. In such a case, sort these nodes by their values.

Return _the**vertical order traversal** of the binary tree_.

**Example 1:**

![](./images/lc_0987_vertical_order_traversal_of_a_binary_tree_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [[9],[3,15],[20],[7]]
    **Explanation:**
    Column -1: Only node 9 is in this column.
    Column 0: Nodes 3 and 15 are in this column in that order from top to bottom.
    Column 1: Only node 20 is in this column.
    Column 2: Only node 7 is in this column.

**Example 2:**

![](./images/lc_0987_vertical_order_traversal_of_a_binary_tree_img2.jpg)
    
    
    **Input:** root = [1,2,3,4,5,6,7]
    **Output:** [[4],[2],[1,5,6],[3],[7]]
    **Explanation:**
    Column -2: Only node 4 is in this column.
    Column -1: Only node 2 is in this column.
    Column 0: Nodes 1, 5, and 6 are in this column.
              1 is at the top, so it comes first.
              5 and 6 are at the same position (2, 0), so we order them by their value, 5 before 6.
    Column 1: Only node 3 is in this column.
    Column 2: Only node 7 is in this column.
    

**Example 3:**

![](./images/lc_0987_vertical_order_traversal_of_a_binary_tree_img3.jpg)
    
    
    **Input:** root = [1,2,3,4,6,5,7]
    **Output:** [[4],[2],[1,5,6],[3],[7]]
    **Explanation:**
    This case is the exact same as example 2, but with nodes 5 and 6 swapped.
    Note that the solution remains the same since 5 and 6 are in the same location and should be ordered by their values.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `0 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 99.53% 🔥] | Easy Explanation and Code using DFS | Java, Python, C++, JavaScript — [`Solution0987_VerticalOrderTraversalOfABinaryTree.java`](./Solution0987_VerticalOrderTraversalOfABinaryTree.java)

#### 📝 Explanation

**🧠 Intuition**

To visualize a binary tree vertically, we treat each node as having `(row, col)` coordinates.

* The root starts at `(0, 0)`
* Left child moves to `(row + 1, col - 1)`
* Right child moves to `(row + 1, col + 1)`

If we collect all nodes with their `(col, row, value)` and sort:

1. First by column
2. Then by row
3. Then by value

We can group them column-wise and return the vertical order traversal.

---

**🧩 Approach**

1. **DFS Traversal**:
   Perform a depth-first search, and for each node, record its `(col, row, value)` in a list.

2. **Sorting**:
   Sort the collected list of nodes with the rules:

   * By `col` (left to right)
   * Then by `row` (top to bottom)
   * Then by value (if same col and row)

3. **Grouping**:
   Traverse the sorted list and group values by the column number.

---

**📊 Complexity**

* **Time Complexity:**
  $O(N \log N)$ for sorting, where $N$ is the number of nodes

* **Space Complexity:**
  $O(N)$ for storing node info and result list

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/solutions/7018292/)_

```java
import java.util.*;

public class Solution0987_VerticalOrderTraversalOfABinaryTree {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<int[]> nodes = new ArrayList<>();
        
        // Step 1: DFS to collect all (col, row, val)
        dfs(root, 0, 0, nodes);

        // Step 2: Sort by col, then row, then value
        nodes.sort((a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);     // col
            if (a[1] != b[1]) return Integer.compare(a[1], b[1]);     // row
            return Integer.compare(a[2], b[2]);                       // value
        });

        List<List<Integer>> result = new ArrayList<>();
        int prevCol = Integer.MIN_VALUE;

        // Step 3: Group by column
        for (int[] node : nodes) {
            int col = node[0], val = node[2];
            if (col != prevCol) {
                result.add(new ArrayList<>());
                prevCol = col;
            }
            result.get(result.size() - 1).add(val);
        }

        return result;
    }

    // DFS helper to collect column, row, and value
    private void dfs(TreeNode node, int row, int col, List<int[]> nodes) {
        if (node == null) return;
        nodes.add(new int[]{col, row, node.val});
        dfs(node.left, row + 1, col - 1, nodes);   // Left child
        dfs(node.right, row + 1, col + 1, nodes);  // Right child
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0987_VerticalOrderTraversalOfABinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0987_vertical_order_traversal_of_a_binary_tree/java/Solution0987_VerticalOrderTraversalOfABinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
