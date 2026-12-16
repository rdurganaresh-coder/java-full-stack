<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #404 — Sum of Left Leaves

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#404** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0404_SumOfLeftLeaves.java`](./Solution0404_SumOfLeftLeaves.java) | [Open Problem](https://leetcode.com/problems/sum-of-left-leaves/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the sum of all left leaves._

A **leaf** is a node with no children. A **left leaf** is a leaf that is the left child of another node.

**Example 1:**

![](./images/lc_0404_sum_of_left_leaves_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** 24
    **Explanation:** There are two left leaves in the binary tree, with values 9 and 15 respectively.
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** 0
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `-1000 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats || Easy & Simple JAVA Solution — [`Solution0404_SumOfLeftLeaves.java`](./Solution0404_SumOfLeftLeaves.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

- We are given `root` of a binary tree.
- We need to find the the sum of all left leaves.

**\uD83E\uDDE0Thinking Behind the Solution**

To solve this question we need to traverse tree, now common traversal techniques to traverse are BFS and DFS. Now you are supposed to identify which traversal method is best suited for the problem of finding the sum of left leaves in a binary tree, DFS (Depth-First Search) is indeed more straightforward and suitable than BFS (Breadth-First Search).

Here\'s why DFS is preferred for this task:

- **Depth-First Search (DFS)**: DFS is suitable for problems where you need to explore as far as possible along each branch before backtracking which perfectly alings to our problem requirement.

- **Breadth-First Search (BFS)**: BFS can also be used be solve this problem but with little more modifications to the traversal. Because BFS is ideal for finding the shortest path in an unweighted graph or tree. It explores all the neighboring nodes at the present depth before moving on to nodes at the next depth level.

**1\uFE0F\u20E3 Approach(BFS\uD83E\uDD13)\u2705**

1. **Initialize Variables**:
   - Use a queue for BFS traversal. Each element in the queue will be a tuple `(node, is_left)`, where `node` is the current node being processed and `is_left` is a boolean flag indicating whether the node is a left child of its parent.
   - Initialize `total_sum` to accumulate the sum of values of left leaves.

2. **BFS Traversal**:
   - Start BFS traversal from the root of the tree.
   - Enqueue the root node along with the `is_left` flag set to `False` (since the root has no parent).

3. **Iterate Using Queue**:
   - While the queue is not empty:
     - Dequeue a node from the front of the queue.
     - Check if the dequeued node is a left leaf:
       - If `is_left` is `True` (indicating the node is a left child) and the node is a leaf (i.e., both left and right children are `None`), add the value of this node to `total_sum`.
     - Enqueue the left child (if exists) with `is_left` set to `True`.
     - Enqueue the right child (if exists) with `is_left` set to `False`.

4. **Process Each Node**:
   - For each node dequeued from the queue:
     - If the node is a left leaf (i.e., `is_left` is `True` and it has no children), add its value to `total_sum`.
     - Enqueue the left and right children (if they exist) into the queue with appropriate `is_left` flags.

5. **Return the Result**:
   - After processing all nodes using BFS, return `total_sum` which represents the sum of values of all left leaves in the binary tree.

**Let\'s walkthrough\uD83D\uDEB6\uD83C\uDFFB\u200D\u2642\uFE0F the implementation process with an example for better understanding\uD83C\uDFAF**

Let\'s walk through the code step by step with the input `root = [3,9,20,null,null,15,7]`.
 - Iteration 1:

- Iteration 2:

- Iteration 3:

- Iteration 4:

- Iteration 5:

- Final Total Sum

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB(BFS\uD83E\uDD13)**

**2\uFE0F\u20E3 Approach(DFS\uD83D\uDE0E)\u2705**

1. **DFS Traversal**:
   - We\'ll use a recursive DFS approach to traverse the binary tree.
   - Start by defining a recursive function `dfs(node, isLeft)`, where `node` represents the current node being processed and `isLeft` indicates whether the current node is a left child of its parent.

2. **Base Case**:
   - If the `node` is `None` (i.e., we\'ve reached a leaf beyond the tree), return `0`.

3. **Leaf Node Check**:
   - Check if the current `node` is a leaf node (i.e., it has no left or right child).
   - If it\'s a leaf node and is a left child (`isLeft` is `True`), return its value (`node.val`) as it\'s a left leaf. If not a left leaf (`isLeft` is `False`), return `0`.

4. **Recursive Calls**:
   - If the current `node` is not a leaf node, recursively calculate the sum of left leaves for its left and right children.
   - For the left child (`node.left`), call `dfs(node.left, True)` to indicate that it\'s a left child.
   - For the right child (`node.right`), call `dfs(node.right, False)` as it\'s not a left child.

5. **Sum Calculation**:
   - In the `dfs` function, sum up the results of left leaves (`leftSum`) and right nodes (`rightSum`) obtained from the recursive calls.
   - The final result for the current node will be `leftSum + rightSum`.

6. **Initial Call**:
   - Start the traversal by calling `dfs(root, False)`, where `root` is the root of the binary tree and `False` indicates that the root is not a left child.

**Let\'s walkthrough\uD83D\uDEB6\uD83C\uDFFB\u200D\u2642\uFE0F the implementation process with an example for better understanding\uD83C\uDFAF**

Let\'s walk through the code step by step with the input `root = [3,9,20,null,null,15,7]`.
- Iteration 1:

- Iteration 2:

- Iteration 3:

- Iteration 4:

- Iteration 5:

- Final sum of Left Leaves:

**Code\uD83D\uDC68\uD83C\uDFFB\u200D\uD83D\uDCBB(DFS\uD83D\uDE0E)**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-left-leaves/solutions/5019128/)_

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
public class Solution0404_SumOfLeftLeaves {
    public int sumOfLeftLeaves(TreeNode root) {
        return helper(root,false);

    }
    
    public int helper(TreeNode root, boolean isleft){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return isleft ? root.val : 0;
        }
        
        

        int a = helper(root.left,true);
        int b = helper(root.right,false);

        return a+b;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0404_SumOfLeftLeavesTest.java`](../../../../../../test/java/leetcode/trees/lc_0404_sum_of_left_leaves/java/Solution0404_SumOfLeftLeavesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
