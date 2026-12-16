<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1379 — Find a Corresponding Node of a Binary Tree in a Clone of That Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1379** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1.java`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1.java) · [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2.java`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2.java) · [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3.java`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two binary trees `original` and `cloned` and given a reference to a node `target` in the original tree.

The `cloned` tree is a **copy of** the `original` tree.

Return _a reference to the same node_ in the `cloned` tree.

**Note** that you are **not allowed** to change any of the two trees or the `target` node and the answer **must be** a reference to a node in the `cloned` tree.

**Example 1:**

![](./images/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that_img1.png)
    
    
    **Input:** tree = [7,4,3,null,null,6,19], target = 3
    **Output:** 3
    **Explanation:** In all examples the original and cloned trees are shown. The target node is a green node from the original tree. The answer is the yellow node from the cloned tree.
    

**Example 2:**

![](./images/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that_img2.png)
    
    
    **Input:** tree = [7], target =  7
    **Output:** 7
    

**Example 3:**

![](./images/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that_img3.png)
    
    
    **Input:** tree = [8,null,6,null,5,null,4,null,3,null,2,null,1], target = 4
    **Output:** 4
    

**Constraints:**

  * The number of nodes in the `tree` is in the range `[1, 10^4]`.
  * The values of the nodes of the `tree` are unique.
  * `target` node is a node from the `original` tree and is not `null`.



**Follow up:** Could you solve the problem if repeated values on the tree are allowed?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1.java`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---
**Hint**:

Description says cloned tree is a full copy of original one.
In addtion, it also guarantees target node is selected from original tree.

That is, the **topology** for both cloned tree and original tree **is the same**.

Therefore, we can develop a paired DFS or BFS traversal algorithm to locate the target by directly [checking identity with is operator](https://docs.python.org/3/reference/expressions.html#is-not) without comparing node.val.

---

**Implementation** by paired DFS

Python:

---

Javascript:

---

Java:

---

C++

---

Share another two implementation:

**Implementation** by paired DFS:

---

**Implementation** by paired BFS:

---

Reference:

[1] [Python official docs about **is** and **is not** operator](https://docs.python.org/3/reference/expressions.html#is-not)

[2] [Python official docs about generator and **yield** statement](https://docs.python.org/3/howto/functional.html#generators)

_Explanation source: [original post](https://leetcode.com/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/solutions/997851/)_

```java
import java.util.*;

public class Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1 {
    TreeNode ans, target;
    
    public void inorder(TreeNode o, TreeNode c) {
        if (o != null) {
            inorder(o.left, c.left);
            if (o == target) {
                ans = c;    
            }
            inorder(o.right, c.right);    
        }
    }
    
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        this.target = target;
        inorder(original, cloned);
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2.java`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2.java)

```java
import java.util.*;

public class Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2 {
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        Deque<TreeNode> stack_o = new ArrayDeque();
        Deque<TreeNode> stack_c = new ArrayDeque();
        TreeNode node_o = original, node_c = cloned;

        while (!stack_o.isEmpty() || node_o != null) {
            while (node_o != null) {
                stack_o.add(node_o);
                stack_c.add(node_c);

                node_o = node_o.left;
                node_c = node_c.left;
            }
            node_o = stack_o.removeLast();
            node_c = stack_c.removeLast();
            if (node_o == target) {
                return node_c;
            }
            node_o = node_o.right;
            node_c = node_c.right;
        }
        return null;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3.java`](./Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3.java)

```java
import java.util.*;

public class Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3 {
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        Deque<TreeNode> queue_o = new ArrayDeque();
        queue_o.offer(original);
        
        Deque<TreeNode> queue_c = new ArrayDeque();
        queue_c.offer(cloned);

        while (!queue_o.isEmpty()) {
            TreeNode node_o = queue_o.poll();
            TreeNode node_c = queue_c.poll();
            
            if (node_o == target) {
                return node_c;   
            }
            
            if (node_o.left != null) {
                queue_o.offer(node_o.left);
                queue_c.offer(node_c.left);
            }
            if (node_o.right != null) {
                queue_o.offer(node_o.right);
                queue_c.offer(node_c.right);
            }
        }
        return null;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that/java/Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach1Test.java)
- [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that/java/Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach2Test.java)
- [`Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1379_find_a_corresponding_node_of_a_binary_tree_in_a_clone_of_that/java/Solution1379_FindACorrespondingNodeOfABinaryTreeInACloneOfThatTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
