<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #199 — Binary Tree Right Side View

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#199** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0199_BinaryTreeRightSideView_Approach1.java`](./Solution0199_BinaryTreeRightSideView_Approach1.java) · [`Solution0199_BinaryTreeRightSideView_Approach2.java`](./Solution0199_BinaryTreeRightSideView_Approach2.java) · [`Solution0199_BinaryTreeRightSideView_Approach3.java`](./Solution0199_BinaryTreeRightSideView_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-tree-right-side-view/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, imagine yourself standing on the **right side** of it, return _the values of the nodes you can see ordered from top to bottom_.

**Example 1:**

**Input:** root = [1,2,3,null,5,null,4]

**Output:** [1,3,4]

**Explanation:**

![](./images/lc_0199_binary_tree_right_side_view_img1.png)

**Example 2:**

**Input:** root = [1,2,3,4,null,null,null,5]

**Output:** [1,3,4,5]

**Explanation:**

![](./images/lc_0199_binary_tree_right_side_view_img2.png)

**Example 3:**

**Input:** root = [1,null,3]

**Output:** [1,3]

**Example 4:**

**Input:** root = []

**Output:** []

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Detailed BFS Guide | O(n) | C++ and others ✅ — [`Solution0199_BinaryTreeRightSideView_Approach1.java`](./Solution0199_BinaryTreeRightSideView_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When viewing a binary tree from the right side, only the rightmost node at each depth is visible. That means for every level of the tree, we need to capture the last node in that level’s traversal.

**Approach**

<!-- Add ascii flow diagrams/charts, illustrate heaviliy -->

We can solve this with BFS (level order traversal):
1. Use a queue to traverse the tree level by level.
2. At each level, iterate through all nodes.
3. The last node in the level (rightmost one) is added to the result.
4. Push children (left, then right) to continue traversal.

**Visual Approach**

Here's how our algorithm thinks through the problem:

**Algorithm Flow Chart**

**Test Cases**

**Test Case 1: Standard Tree**

**Test Case 2: Only Left Children**

**Test Case 3: Single Node**

**Test Case 4: Empty Tree**

**Complexity**

- Time complexity: $$O(n)$$ &mdash; We visit each node once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$ &mdash; The queue can hold up to all nodes at the widest level.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-right-side-view/solutions/7191855/)_

```java
import java.util.*;

public class Solution0199_BinaryTreeRightSideView_Approach1 {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                // last node at this level
                if (i == size - 1) res.add(node.val);
                // add kids
                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: 【Video】BFS & DFS Solution — [`Solution0199_BinaryTreeRightSideView_Approach2.java`](./Solution0199_BinaryTreeRightSideView_Approach2.java)

#### 📝 Explanation

**Intuition**

Using BFS.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

The first key point is that we need to find the rightmost node at each level of the tree, so it's natural to use BFS to traverse the nodes level by level — this is something most people can easily imagine.

The second key point is that instead of traversing from right to left, it's actually better to traverse from left to right. The reason is that if we go from left to right, the last node we encounter at each level will be the rightmost one. In that case, we can simply update the target node whenever we find a new one, and by the end of the level, we’ll have the correct rightmost node. See the solution codes below.

**How it works**

First of all, we traverse a top level which is node `1`. We initialize deque with root node, so we already have node `1` in deque.

Pop the most left node in deque which is the current most right node at current level. Then check if the node has child nodes. In this case, node `1` has node `2` and node `3`. Add them to deque so that we can traverse them at the next level.

At last, if right is not `null`, add right to `res`.

We will repeat the same algorithm until deque is empty. I'll speed up.

This is the second level.

Next, this is the third level.

Next, we don't have any nodes in deque, so we stop traversing.

---

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. **Initialize**

- Create an empty list `res` to store the result (rightmost values at each level).
- Create a queue `q` using `deque()` for BFS traversal.
- Add the `root` node to the queue.

---

**2. **Start BFS Loop**

- While the queue is not empty:
  - Set a placeholder `right_side = None` to keep track of the last non-null node at the current level.

---

**3. **Process One Level at a Time**

- For every node in the current level (determined by `len(q)`):
  - Remove (`popleft`) a node from the front of the queue.
  - If the node is not `None`:
    - Update `right_side` to this node (we're scanning left → right, so the last non-null node is the rightmost one).
    - Add the node’s left and right children to the queue **(even if they are `None`)**.

---

**4. **After the Level is Processed**

- If `right_side` is not `None`, add its value to the result list `res`.

---

**5. **Repeat**

- Go back to Step 2 until the queue is empty.

---

**6. **Return the Result**

---

**Coding Exercise 1**

What if we have to traverse from right to left.

**Coding Exercise 2**

DFS solution

---

Thank you for reading my post.

⭐️ Other Tree Question

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-right-side-view/solutions/6816129/)_

```java
import java.util.*;

public class Solution0199_BinaryTreeRightSideView_Approach2 {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if (root != null) q.offer(root);

        while (!q.isEmpty()) {
            TreeNode rightSide = null;
            int size = q.size();

            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                if (node != null) {
                    rightSide = node;
                    if (node.left != null) q.offer(node.left);
                    if (node.right != null) q.offer(node.right);
                }
            }

            if (rightSide != null) {
                res.add(rightSide.val);
            }
        }

        return res;        
    }
}
```

### 💡 Approach 3: Easy Solution 🔥|| HandWritten Notes++ 😎 2 Approaches|| Java, C++, Python — [`Solution0199_BinaryTreeRightSideView_Approach3.java`](./Solution0199_BinaryTreeRightSideView_Approach3.java)

#### 📝 Explanation

**Intuition & Approach**

<!-- Describe your first thoughts on how to solve this problem. -->

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-right-side-view/solutions/6565253/)_

```java
import java.util.*;

public class Solution0199_BinaryTreeRightSideView_Approach3 {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ll = new ArrayList<>();
        if (root == null) return ll; 
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            int n = q.size();
            TreeNode rv = null;
            while(n-->0){
                rv = q.poll();
                if (rv.left != null) q.add(rv.left);
                if (rv.right != null) q.add(rv.right);
            }
            ll.add(rv.val);
        }
        return ll;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0199_BinaryTreeRightSideView_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0199_binary_tree_right_side_view/java/Solution0199_BinaryTreeRightSideView_Approach1Test.java)
- [`Solution0199_BinaryTreeRightSideView_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0199_binary_tree_right_side_view/java/Solution0199_BinaryTreeRightSideView_Approach2Test.java)
- [`Solution0199_BinaryTreeRightSideView_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0199_binary_tree_right_side_view/java/Solution0199_BinaryTreeRightSideView_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
