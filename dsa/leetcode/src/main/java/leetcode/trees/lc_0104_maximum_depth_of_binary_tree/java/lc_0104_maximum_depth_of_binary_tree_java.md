<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #104 — Maximum Depth of Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#104** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0104_MaximumDepthOfBinaryTree_Approach1.java`](./Solution0104_MaximumDepthOfBinaryTree_Approach1.java) · [`Solution0104_MaximumDepthOfBinaryTree_Approach2.java`](./Solution0104_MaximumDepthOfBinaryTree_Approach2.java) · [`Solution0104_MaximumDepthOfBinaryTree_Approach3.java`](./Solution0104_MaximumDepthOfBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-depth-of-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _its maximum depth_.

A binary tree's **maximum depth** is the number of nodes along the longest path from the root node down to the farthest leaf node.

**Example 1:**

![](./images/lc_0104_maximum_depth_of_binary_tree_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** root = [1,null,2]
    **Output:** 2
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-100 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】DFS and BFS Solution — [`Solution0104_MaximumDepthOfBinaryTree_Approach1.java`](./Solution0104_MaximumDepthOfBinaryTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Using DFS and BFS

---

**Solution Video**

**[⭐️ Maximum Depth of Binary Tree video is available from here](https://youtu.be/hzvoLZatGYw)**

Thank you for your support!

---

**Approach**

Let me explain 2 ways.

**Solution 1 - DFS**

Let's think about subtree with `20` and `7`. From `20`, we have two choice.

- one is to take depth of left side
- the other is to take depth of right side

In this case, we should take depth of right side, because

Depth of subtree of `20` and `7` is `2`, but now we have `1` as a maximum depth. This happens **because the current node is not yet taken into account.** So when we go back to root node(= `3`), the formula should be

`1` is for current node.
`max(left, right)` is maximum depth of left or right from a current node.

From node `3`,

---

---

**Complexity**

- Time complexity: $$O(n)$$
$$n$$ is the total number of nodes in the binary tree.

- Space complexity: $$O(h)$$
$$h$$ is the height of the binary tree. but in the worst case, it can be as large as $$O(n)$$.

**Step by Step Algorithm**

**Step 1: Base Case**

- **Code:**

- If the current node (`root`) is `None`:
  - Return `0` because an empty subtree has a depth of `0`.

---

**Step 2: Recursive Calls**

- **Code (integrated with Step 3):**

- The function makes recursive calls to compute:
  - The depth of the left subtree (`self.maxDepth(root.left)`).
  - The depth of the right subtree (`self.maxDepth(root.right)`).

---

**Step 3: Compute Maximum Depth**

- After computing the depths of the left and right subtrees:
  - Use `max(self.maxDepth(root.left), self.maxDepth(root.right))` to get the maximum depth of the two subtrees.
  - Add `1` to account for the current node.

---

---

---

**Solution 2 - BFS**

Basically, we iterate through `① → ② → ③`. When we go down to the next level, we will add `+1` to depth.

To do that, we use `queue` initialized with root node.

Take `3` from queue and check `3` has left child and right child. If it has, add the child to queue.

Next iteration is `9` and `20` at one time.

Next iteration is `7` at one time.

There is not node in queue.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
$$n$$ is the total number of nodes in the binary tree.

- Space complexity: $$O(w)$$
$$w$$ is the maximum width of the tree (worst-case $$O(n)$$).

**Step by Step Algorithm**

**Step 1: Handle the Base Case**

- **Code:**

- If the input tree is empty (`root` is `None`), return `0` because an empty tree has no depth.

**Step 2: Initialize the BFS Queue**

- **Code:**

- Create a queue (`q`) using `deque` to store nodes to be processed.
- Add the root node to the queue.
- Initialize `depth` to `0` to track the levels of the tree.

**Step 3: Process Nodes Level by Level**

- **Code:**

- Start a `while` loop that runs as long as there are nodes in the queue:
  - Increment the `depth` by `1` for each level of the tree.

**Step 4: Process All Nodes at the Current Level**

- **Code:**

- Use a `for` loop to process all nodes currently in the queue (i.e., nodes at the same level).
- `len(q)` determines how many nodes are at the current level.
- Remove a node (`node`) from the front of the queue using `popleft`.

**Step 5: Add the Children of the Current Node**

- **Code:**

- If the current node (`node`) has a left child, add it to the queue.
- If the current node has a right child, add it to the queue.
- This ensures all nodes at the next level are queued for processing.

**Step 6: Repeat Until the Queue is Empty**

- Continue the `while` loop until all levels of the tree have been processed (i.e., the queue is empty).

**Step 7: Return the Final Depth**

- **Code:**

- Once the queue is empty, all levels of the tree have been processed.
- Return the value of `depth`, which represents the maximum depth of the tree.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Tree Question Video**

**[⭐️ Invert Binary Tree video is available from here](https://youtu.be/0Fy-Lz231UE)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-depth-of-binary-tree/solutions/6093733/)_

```java
import java.util.*;

public class Solution0104_MaximumDepthOfBinaryTree_Approach1 {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));        
    }
}
```

### 💡 Approach 2: Easiest Way ✅ | Beginner friendly | Beats 100% 🔥| Dry Run with Diagrams — [`Solution0104_MaximumDepthOfBinaryTree_Approach2.java`](./Solution0104_MaximumDepthOfBinaryTree_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The maximum depth of a binary tree is the longest path from the root node to a leaf node. A simple way to think about this is recursively: the depth of a tree is 1 plus the maximum depth of its left and right subtrees. This approach naturally lends itself to a recursive solution where we break down the problem into smaller, identical subproblems.

**Approach**

<!-- Describe your approach to solving the problem. -->
The most intuitive and elegant approach is to use recursion (Depth-First Search).

1. Base Case: The simplest possible tree is an empty one. If the root is null, there are no nodes, so its depth is 0. This is our stopping condition for the recursion.

2. Recursive Step: If the root is not null, we can calculate its depth by considering the depths of its children.

- First, we recursively find the maximum depth of the left subtree by calling maxDepth(root.left).

- Next, we recursively find the maximum depth of the right subtree by calling maxDepth(root.right).

- The total depth of the current tree is 1 (for the current node) plus the maximum of the depths of its left and right children.

3. Return Value: The function returns this calculated depth. The recursion unwinds, with each level adding 1 to the count until the initial call returns the final maximum depth of the entire tree.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We visit each node of the tree exactly once. Therefore, the time complexity is linear with respect to the number of nodes, n.

- Space complexity: O(h)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
The space complexity is determined by the maximum depth of the recursion call stack. In the worst-case scenario, the tree is completely skewed (like a linked list), and the recursion depth can go up to n nodes. In the best-case scenario (a perfectly balanced tree), the depth is log(n). Therefore, the space complexity is proportional to the height of the tree, h.

**Dry Run**

Let's take an example of a binary tree for a dry run of this approach.

1. When function is called, it checks for the base case. Here base case is not satisfied so, it calls maxDepth(root-> left) first recursively for root = 10.

2. In the new function, it checks for base case and then calls for maxDepth(root-> left) again for the root=20.

3. Now again maxDepth(root-> left) called again for root=40. Here, base case is reached where root=NULL so it returns 0.

4. Now, maxDepth(root-> right) is called for root=40. Here also, base case is reached and hence, returns 0.

5. Now, 1+ max(0,0) = 1 is returned. For a node, it is only calculated when we have got values from both its left and right.

6. Similarly, for node 20, we got value = 1 from its right.

7. Now, 1+max(1,1) is returned i.e. 2.

8. Now, maxDepth(root-> right) is called for root=10.

9. We got value = 3 from the right subtree of Node 10.

10. Finally, 1 + max(2,3) is returned in last as there are no functions left in the call stack. The answer obtained here is 4.

**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/maximum-depth-of-binary-tree/solutions/7179285/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */
public class Solution0104_MaximumDepthOfBinaryTree_Approach2 {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        
        return 1 + Math.max(leftDepth, rightDepth);
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0104_MaximumDepthOfBinaryTree_Approach3.java`](./Solution0104_MaximumDepthOfBinaryTree_Approach3.java)

```java
import java.util.*;

public class Solution0104_MaximumDepthOfBinaryTree_Approach3 {

    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0104_MaximumDepthOfBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0104_maximum_depth_of_binary_tree/java/Solution0104_MaximumDepthOfBinaryTree_Approach1Test.java)
- [`Solution0104_MaximumDepthOfBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0104_maximum_depth_of_binary_tree/java/Solution0104_MaximumDepthOfBinaryTree_Approach2Test.java)
- [`Solution0104_MaximumDepthOfBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0104_maximum_depth_of_binary_tree/java/Solution0104_MaximumDepthOfBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
