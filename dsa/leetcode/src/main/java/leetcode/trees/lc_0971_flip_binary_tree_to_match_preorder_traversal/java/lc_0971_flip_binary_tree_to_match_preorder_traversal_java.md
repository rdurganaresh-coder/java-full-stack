<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #971 — Flip Binary Tree To Match Preorder Traversal

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#971** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1.java`](./Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1.java) · [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2.java`](./Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2.java) | [Open Problem](https://leetcode.com/problems/flip-binary-tree-to-match-preorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree with `n` nodes, where each node is uniquely assigned a value from `1` to `n`. You are also given a sequence of `n` values `voyage`, which is the **desired** [**pre-order traversal**](https://en.wikipedia.org/wiki/Tree_traversal#Pre-order) of the binary tree.

Any node in the binary tree can be **flipped** by swapping its left and right subtrees. For example, flipping node 1 will have the following effect:

![](./images/lc_0971_flip_binary_tree_to_match_preorder_traversal_img1.jpg)

Flip the **smallest** number of nodes so that the **pre-order traversal** of the tree **matches** `voyage`.

Return _a list of the values of all**flipped** nodes. You may return the answer in **any order**. If it is **impossible** to flip the nodes in the tree to make the pre-order traversal match _`voyage` _, return the list_`[-1]`.

**Example 1:**

![](./images/lc_0971_flip_binary_tree_to_match_preorder_traversal_img2.png)
    
    
    **Input:** root = [1,2], voyage = [2,1]
    **Output:** [-1]
    **Explanation:** It is impossible to flip the nodes such that the pre-order traversal matches voyage.
    

**Example 2:**

![](./images/lc_0971_flip_binary_tree_to_match_preorder_traversal_img3.png)
    
    
    **Input:** root = [1,2,3], voyage = [1,3,2]
    **Output:** [1]
    **Explanation:** Flipping node 1 swaps nodes 2 and 3, so the pre-order traversal matches voyage.

**Example 3:**

![](./images/lc_0971_flip_binary_tree_to_match_preorder_traversal_img4.png)
    
    
    **Input:** root = [1,2,3], voyage = [1,2,3]
    **Output:** []
    **Explanation:** The tree's pre-order traversal already matches voyage, so no nodes need to be flipped.
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `n == voyage.length`
  * `1 <= n <= 100`
  * `1 <= Node.val, voyage[i] <= n`
  * All the values in the tree are **unique**.
  * All the values in `voyage` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1.java`](./Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1.java)

```java
import java.util.*;

public class Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1 {
    List<Integer> flipped;
    int index;
    int[] voyage;

    public List<Integer> flipMatchVoyage(TreeNode root, int[] voyage) {
        flipped = new ArrayList();
        index = 0;
        this.voyage = voyage;

        dfs(root);
        if (!flipped.isEmpty() && flipped.get(0) == -1) {
            flipped.clear();
            flipped.add(-1);
        }

        return flipped;
    }

    public void dfs(TreeNode node) {
        if (node != null) {
            if (node.val != voyage[index++]) {
                flipped.clear();
                flipped.add(-1);
                return;
            }

            if (index < voyage.length && node.left != null &&
                    node.left.val != voyage[index]) {
                flipped.add(node.val);
                dfs(node.right);
                dfs(node.left);
            } else {
                dfs(node.left);
                dfs(node.right);
            }
        }
    }
}
```

### 💡 Approach 2: Easy code in java using DFS — [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2.java`](./Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2.java)

#### 📝 Explanation

We want the tree’s **preorder traversal** (root → left → right) to exactly match the given array `voyage`. We are allowed to “flip” a node, which means swapping its left and right children, but we want to do this only when absolutely necessary. If at some point the `voyage` cannot be matched even after flipping, then the answer must be `[-1]`.

To achieve this, the code performs a **DFS traversal** of the tree while keeping a global index `i` that moves along the `voyage` array. This index `i` tells us which value we are expecting to see next in the preorder traversal.

Here’s the step-by-step intuition:

1. **Check the root against voyage**

   * At every DFS call, we first check if the current node’s value matches `voyage[i]`.
   * If it doesn’t match, then the whole traversal can never be made to look like `voyage`, because preorder must visit this node now. In this case, we clear the answer list and set it to `[-1]`, meaning impossible.

2. **Move to children in preorder**

   * If the root matches, increment `i` (we consumed this value in `voyage`).
   * Next, in preorder, we must process `root.left` and then `root.right`.
   * But we must check if this is actually consistent with `voyage`.

3. **When to flip?**

   * Look at `voyage[i]`, which is the **next expected value**.
   * If `root.left` is not null but `root.left.val != voyage[i]`, it means the voyage expects the right child before the left child.
   * This is exactly when we must flip the current node:

     * Add the current node’s value to the `ans` list (because this node is flipped).
     * Then recurse into `root.right` first, then `root.left`.
   * If no flip is required (either left child is null or its value matches `voyage[i]`), just recurse normally: left first, then right.

4. **Impossible detection**

   * The DFS carries a safeguard: if at any point we marked the answer as `[-1]`, further recursion just stops immediately.
   * This avoids wasting time once we know it’s impossible.

5. **Final result**

   * If everything matched correctly, the answer list contains all nodes where flips were necessary.
   * If mismatch happened, the answer is just `[-1]`.

---
**Why this approach works**

* Preorder is strict: root must match voyage\[i] first. That’s why we check immediately at every node.
* Flips are only necessary if the next voyage value doesn’t match the left child — because that means voyage wants the right child earlier.
* Sorting the traversal order dynamically based on voyage ensures minimal flips, since we only flip when voyage absolutely forces us to.
* Using DFS ensures we naturally explore preorder while comparing against voyage.
* By carrying a global index, we avoid reconstructing traversals and instead “walk side by side” with voyage.

---

👉 One-sentence essence:
**Do a preorder DFS while walking through voyage with an index; if the current node doesn’t match, it’s impossible, and if voyage expects the right child before the left, flip this node and record it.**

_Explanation source: [original post](https://leetcode.com/problems/flip-binary-tree-to-match-preorder-traversal/solutions/7146187/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2 {
    List<Integer> ans = new ArrayList<>();
    int i = 0;
    public List<Integer> flipMatchVoyage(TreeNode root, int[] voyage) {
        dfs(root, voyage);
        return ans;
    }
    private void dfs(TreeNode root, int[] v){
        if(root == null || (ans.size() > 0 && ans.get(ans.size()-1) == -1)){
            return;
        }
        if(root.val != v[i++]){
            ans = new ArrayList<>();
            ans.add(-1);
        }
        else if(root.left != null && root.left.val != v[i]){
            ans.add(root.val);
            dfs(root.right, v);
            dfs(root.left, v);
        }
        else{
            dfs(root.left, v);
            dfs(root.right, v);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0971_flip_binary_tree_to_match_preorder_traversal/java/Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach1Test.java)
- [`Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0971_flip_binary_tree_to_match_preorder_traversal/java/Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
