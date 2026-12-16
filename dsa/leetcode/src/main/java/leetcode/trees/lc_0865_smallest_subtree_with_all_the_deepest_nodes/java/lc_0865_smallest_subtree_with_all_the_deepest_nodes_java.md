<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #865 — Smallest Subtree with all the Deepest Nodes

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#865** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor, DP on Trees | [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1.java`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1.java) · [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2.java`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2.java) · [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3.java`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-subtree-with-all-the-deepest-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, the depth of each node is **the shortest distance to the root**.

Return _the smallest subtree_ such that it contains **all the deepest nodes** in the original tree.

A node is called **the deepest** if it has the largest depth possible among any node in the entire tree.

The **subtree** of a node is a tree consisting of that node, plus the set of all descendants of that node.

**Example 1:**

![](./images/lc_0865_smallest_subtree_with_all_the_deepest_nodes_img1.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4]
    **Output:** [2,7,4]
    **Explanation:** We return the node with value 2, colored in yellow in the diagram.
    The nodes coloured in blue are the deepest nodes of the tree.
    Notice that nodes 5, 3 and 2 contain the deepest nodes in the tree but node 2 is the smallest subtree among them, so we return it.
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [1]
    **Explanation:** The root is the deepest node in the tree.
    

**Example 3:**
    
    
    **Input:** root = [0,1,3,null,2]
    **Output:** [2]
    **Explanation:** The deepest node in the tree is 2, the valid subtrees are the subtrees of nodes 2, 1 and 0 but the subtree of node 2 is the smallest.
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[1, 500]`.
  * `0 <= Node.val <= 500`
  * The values of the nodes in the tree are **unique**.



**Note:** This question is the same as 1123: <https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/>

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1.java`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1.java)

```java
import java.util.*;

public class Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1 {
    Map<TreeNode, Integer> depth;
    int max_depth;
    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        depth = new HashMap();
        depth.put(null, -1);
        dfs(root, null);
        max_depth = -1;
        for (Integer d: depth.values())
            max_depth = Math.max(max_depth, d);

        return answer(root);
    }

    public void dfs(TreeNode node, TreeNode parent) {
        if (node != null) {
            depth.put(node, depth.get(parent) + 1);
            dfs(node.left, node);
            dfs(node.right, node);
        }
    }

    public TreeNode answer(TreeNode node) {
        if (node == null || depth.get(node) == max_depth)
            return node;
        TreeNode L = answer(node.left),
                 R = answer(node.right);
        if (L != null && R != null) return node;
        if (L != null) return L;
        if (R != null) return R;
        return null;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2.java`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2.java)

```java
import java.util.*;

public class Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2 {
    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        return dfs(root).node;
    }

    // Return the result of the subtree at this node.
    public Result dfs(TreeNode node) {
        if (node == null) return new Result(null, 0);
        Result L = dfs(node.left),
               R = dfs(node.right);
        if (L.dist > R.dist) return new Result(L.node, L.dist + 1);
        if (L.dist < R.dist) return new Result(R.node, R.dist + 1);
        return new Result(node, L.dist + 1);
    }
}

/**
 * The result of a subtree is:
 *       Result.node: the largest depth node that is equal to or
 *                    an ancestor of all the deepest nodes of this subtree.
 *       Result.dist: the number of nodes in the path from the root
 *                    of this subtree, to the deepest node in this subtree.
 */
class Result {
    TreeNode node;
    int dist;
    Result(TreeNode n, int d) {
        node = n;
        dist = d;
    }
}
```

### 💡 Approach 3: Simple Count Of deepest — [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3.java`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3.java)

#### 📝 Explanation

**LeetCode 865 — Smallest Subtree with All the Deepest Nodes**

---

**🧠 Intuition**

Think of the binary tree as a **hierarchy** starting from a root (top) and going downward through children.

- The **depth** of a node is how far it is from the root.
- The **deepest nodes** are those that are **farthest away from the root** (maximum depth).
- There may be:
  - **One deepest node** → that node alone forms the answer.
  - **Multiple deepest nodes** → we need the **smallest subtree** that contains *all* of them.

What does *smallest subtree* really mean?

> It means the **lowest (deepest) node** in the tree such that **all deepest nodes lie inside its subtree**.

This is exactly the definition of the **Lowest Common Ancestor (LCA)** of all deepest nodes.

So the real problem becomes:

> **Find the LCA of all nodes at maximum depth.**

---

**🔍 Key Observations**

1. **All deepest nodes lie on the same level**.
2. If we know:
   - who the deepest nodes are
   - who each node’s parent is
   then we can move upward until all deepest nodes converge at a single node.

3. That meeting point is the root of the **smallest subtree containing all deepest nodes**.

---

**🛠️ Strategy Overview**

We solve this in **two clean phases**:

---

**Phase 1: Find All Deepest Nodes (BFS)**

**Why BFS?**

- Breadth-First Search naturally traverses the tree **level by level**.
- The **last level visited** in BFS contains *all deepest nodes*.

**What we track during BFS**

- A **queue** to traverse level by level.
- A **parent map** to remember each node’s parent (needed later).
- A list that always stores the **current level’s nodes**.
  - After BFS finishes, this list will contain **only deepest nodes**.

**Result of Phase 1**

- A list of all deepest nodes.
- A mapping from every node → its parent.

---

**Phase 2: Move Up Until All Nodes Meet (LCA Logic)**

Now we have multiple deepest nodes. What next?

**Idea**

- Put all deepest nodes into a **set**.
- While the set contains more than one node:
  - Replace every node in the set with its **parent**.
- Eventually, all paths will **merge into a single node**.

Why does this work?

- All nodes move upward **one level at a time**.
- The first point where *all paths intersect* is their **Lowest Common Ancestor**.
- That node is the **smallest subtree root** that contains all deepest nodes.

---

**✅ Final Outcome**

- If there is only one deepest node → return it.
- If there are many → return their **LCA**, found by upward merging.

---

**🧮 Complexity Analysis**

**⏱ Time Complexity: **O(N)**

- **BFS Traversal**: Visits each node once → `O(N)`
- **Upward merging**:
  - In the worst case (a skewed tree), nodes move up `O(H)` times
  - Since `H ≤ N`, total time is still linear

➡️ **Overall: `O(N)`**

---

**📦 Space Complexity: **O(N)**

- **Parent Map**: Stores parent for every node → `O(N)`
- **Queue (BFS)**: Can store up to one full level → `O(N)`
- **Set of deepest nodes**: At most one level → `O(N)`

➡️ **Overall: `O(N)`**

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-subtree-with-all-the-deepest-nodes/solutions/7479342/)_

```java
import java.util.*;

### public class Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3 {
    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        if (root == null) return null;

        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        parent.put(root, null);

        List<TreeNode> lastLevel = new ArrayList<>();

        // BFS traversal
        while (!q.isEmpty()) {
            int size = q.size();
            lastLevel.clear();

            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                lastLevel.add(node);

                if (node.left != null) {
                    parent.put(node.left, node);
                    q.offer(node.left);
                }
                if (node.right != null) {
                    parent.put(node.right, node);
                    q.offer(node.right);
                }
            }
        }

        Set<TreeNode> deepest = new HashSet<>(lastLevel);

        // Move upward until all nodes converge
        while (deepest.size() > 1) {
            Set<TreeNode> next = new HashSet<>();
            for (TreeNode node : deepest) {
                next.add(parent.get(node));
            }
            deepest = next;
        }

        return deepest.iterator().next();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0865_smallest_subtree_with_all_the_deepest_nodes/java/Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1Test.java)
- [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0865_smallest_subtree_with_all_the_deepest_nodes/java/Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2Test.java)
- [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0865_smallest_subtree_with_all_the_deepest_nodes/java/Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
