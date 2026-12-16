<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2331 — Evaluate Boolean Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2331** | 🟢 Easy | Tree, Depth-First Search, Binary Tree | [`Solution2331_EvaluateBooleanBinaryTree_Approach1.java`](./Solution2331_EvaluateBooleanBinaryTree_Approach1.java) · [`Solution2331_EvaluateBooleanBinaryTree_Approach2.java`](./Solution2331_EvaluateBooleanBinaryTree_Approach2.java) · [`Solution2331_EvaluateBooleanBinaryTree_Approach3.java`](./Solution2331_EvaluateBooleanBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/evaluate-boolean-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a **full binary tree** with the following properties:

  * **Leaf nodes** have either the value `0` or `1`, where `0` represents `False` and `1` represents `True`.
  * **Non-leaf nodes** have either the value `2` or `3`, where `2` represents the boolean `OR` and `3` represents the boolean `AND`.



The **evaluation** of a node is as follows:

  * If the node is a leaf node, the evaluation is the **value** of the node, i.e. `True` or `False`.
  * Otherwise, **evaluate** the node's two children and **apply** the boolean operation of its value with the children's evaluations.



Return _the boolean result of**evaluating** the _`root` _node._

A **full binary tree** is a binary tree where each node has either `0` or `2` children.

A **leaf node** is a node that has zero children.

**Example 1:**

![](./images/lc_2331_evaluate_boolean_binary_tree_img1.png)
    
    
    **Input:** root = [2,1,3,null,null,0,1]
    **Output:** true
    **Explanation:** The above diagram illustrates the evaluation process.
    The AND node evaluates to False AND True = False.
    The OR node evaluates to True OR False = True.
    The root node evaluates to True, so we return true.

**Example 2:**
    
    
    **Input:** root = [0]
    **Output:** false
    **Explanation:** The root node is a leaf node and it evaluates to false, so we return false.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `0 <= Node.val <= 3`
  * Every node has either `0` or `2` children.
  * Leaf nodes have a value of `0` or `1`.
  * Non-leaf nodes have a value of `2` or `3`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2331_EvaluateBooleanBinaryTree_Approach1.java`](./Solution2331_EvaluateBooleanBinaryTree_Approach1.java)

```java
import java.util.*;

public class Solution2331_EvaluateBooleanBinaryTree_Approach1 {
    public boolean evaluateTree(TreeNode root) {
        // Handles the case for leaf nodes.
        if (root.left == null && root.right == null) {
            return root.val != 0;
        }

        // Store the evaluations for the left subtree and right subtree.
        boolean evaluateLeftSubtree = evaluateTree(root.left);
        boolean evaluateRightSubtree = evaluateTree(root.right);
        boolean evaluateRoot;
        if (root.val == 2) {
            evaluateRoot = evaluateLeftSubtree | evaluateRightSubtree;
        } else {
            evaluateRoot = evaluateLeftSubtree & evaluateRightSubtree;
        }

        return evaluateRoot;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2331_EvaluateBooleanBinaryTree_Approach2.java`](./Solution2331_EvaluateBooleanBinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution2331_EvaluateBooleanBinaryTree_Approach2 {
    public boolean evaluateTree(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        HashMap<TreeNode, Boolean> evaluated = new HashMap<>();

        while (!st.isEmpty()) {
            TreeNode topNode = st.peek();

            // If the node is a leaf node, store its value in the evaluated hashmap
            // and continue
            if (topNode.left == null && topNode.right == null) {
                st.pop();
                evaluated.put(topNode, topNode.val == 1);
                continue;
            }

            // If both the children have already been evaluated, use their
            // values to evaluate the current node.
            if (evaluated.containsKey(topNode.left) &&
                evaluated.containsKey(topNode.right)) {
                st.pop();
                if (topNode.val == 2) {
                    evaluated.put(topNode,
                            evaluated.get(topNode.left) || evaluated.get(topNode.right));
                } else {
                    evaluated.put(topNode,
                            evaluated.get(topNode.left) && evaluated.get(topNode.right));
                }
            } else {
                // If both the children are not leaf nodes, push the current
                // node along with its left and right child back into the stack.
                st.push(topNode.right);
                st.push(topNode.left);
            }
        }
        
        return evaluated.get(root);
    }
}
```

### 💡 Approach 3: Post-Order Boolean Tree Evaluation | C++ Java Python JS — [`Solution2331_EvaluateBooleanBinaryTree_Approach3.java`](./Solution2331_EvaluateBooleanBinaryTree_Approach3.java)

#### 📝 Explanation

**Intuition**

**The answer for a node depends only on the answers of its two children, so evaluate children first.** A leaf (value 0 or 1) needs no work; it already is its result.

**Approach**

`evaluateTree(root)` first checks `root->val == 0 || root->val == 1`. That can only be a leaf, so it returns the value as a `bool`. Otherwise it stores `a = evaluateTree(root->left)` and `b = evaluateTree(root->right)`, then returns `a || b` when `root->val == 2` and `a && b` when it is 3.

For `[2,1,3,null,null,0,1]`, the left leaf gives true. The `3` node has leaves 0 and 1, so it is `false && true = false`. The root is `true || false`, so the answer is **true**.

*Why is there no null check?* The tree is full: every node has 0 or 2 children, and only leaves have values 0 or 1. A node that gets past the leaf check always has both children.

*Can the recursion get too deep?* A full tree with at most 1000 nodes is at most about 500 levels deep, which is fine for the call stack.

**Complexity**

- Time complexity: $O(n)$ -- every node is evaluated once
- Space complexity: $O(h)$ -- recursion depth, at most about $n / 2$ for a full tree

_Explanation source: [original post](https://leetcode.com/problems/evaluate-boolean-binary-tree/solutions/8639630/)_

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
public class Solution2331_EvaluateBooleanBinaryTree_Approach3 {
    public boolean evaluateTree(TreeNode root) {
        if (root.val == 0 || root.val == 1) {
            return root.val == 1;
        }
        boolean a = evaluateTree(root.left);
        boolean b = evaluateTree(root.right);
        if (root.val == 2) {
            return a || b;
        } else {
            return a && b;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2331_EvaluateBooleanBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2331_evaluate_boolean_binary_tree/java/Solution2331_EvaluateBooleanBinaryTree_Approach1Test.java)
- [`Solution2331_EvaluateBooleanBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2331_evaluate_boolean_binary_tree/java/Solution2331_EvaluateBooleanBinaryTree_Approach2Test.java)
- [`Solution2331_EvaluateBooleanBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2331_evaluate_boolean_binary_tree/java/Solution2331_EvaluateBooleanBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
