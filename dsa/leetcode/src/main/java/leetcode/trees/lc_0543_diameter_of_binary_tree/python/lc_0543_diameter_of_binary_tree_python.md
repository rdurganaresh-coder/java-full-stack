[← Back to Trees & Tries](../../README.md)

# 🧩 #543 — Diameter of Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the length of the**diameter** of the tree_.

The **diameter** of a binary tree is the **length** of the longest path between any two nodes in a tree. This path may or may not pass through the `root`.

The **length** of a path between two nodes is represented by the number of edges between them.

**Example 1:**

![](../java/images/lc_0543_diameter_of_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,2,3,4,5]
    **Output:** 3
    **Explanation:** 3 is the length of the path [4,2,1,3] or [5,2,1,3].
    

**Example 2:**
    
    
    **Input:** root = [1,2]
    **Output:** 1
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-100 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0543_DiameterOfBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0543_diameter_of_binary_tree/Solution0543_DiameterOfBinaryTree_Approach1_test.py) · [`Solution0543_DiameterOfBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0543_diameter_of_binary_tree/Solution0543_DiameterOfBinaryTree_Approach2_test.py) · [`Solution0543_DiameterOfBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_0543_diameter_of_binary_tree/Solution0543_DiameterOfBinaryTree_Approach3_test.py)

### 🐍 Python 1: 【Video】Using DFS - Step by Step Algorithm — [`Solution0543_DiameterOfBinaryTree_Approach1.py`](./Solution0543_DiameterOfBinaryTree_Approach1.py)

#### 📝 Explanation

**Intuition**

Using DFS.

---

**Solution Video**

**[⭐️ 543. Diameter of Binary Tree video is available from here](https://youtu.be/Tu-9JVF0Mz0)**

Thank you for your support!

---

**Approach**

---

◽️ A definition of diameter

The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.

---

Simply, by comparing the length of paths from end to end, we can obtain the longest path. Using DFS, we can increment the length by `1` as we backtrack, which should allow us to find the longest path.

Let's move down to node `4` from root node.

From node `4`, there is no children, so length should be `0`. Let's go back to node `2`.

But before that, let's calculate `current max length`. Current max length should be `current result` or `left + right`.

After that, we should add `1` to longer length of path between left or right to keep the longest length one way path, **because the diameter of a binary tree is the length of the longest path between any two nodes in a tree. We will have one node from subtree from child and have the other node when we go back to parent node.**

Add `1` to longer length between left or right. In this case both side are `0`, so current length should be

We do the same thing for right side of node `2`

Let's go back to node `2` from node `5`

Let's move back to root node from node `2`. But before that let's calculate max length.

Let's go right side of node `1`.

Let's go back to node `1`.

In the end, calculate max length at root node.

I wrote this while half-asleep, so please let me know if there are any mistakes.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(h)$$ or $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Code Part 1: Initializing Variables**

- **Explanation**:
  - `res` is a variable to store the current maximum diameter found during the traversal. It is initialized to 0.

---

**Code Part 2: Inner Function for Depth-First Search (DFS)**

- **Explanation**:
  - A helper function `dfs` is defined to calculate the depth of the binary tree using recursion.
  - If `root` is `None` (i.e., an empty node), the function returns `0`, as the depth at this point is 0.

---

**Code Part 3: Recursive Calls to Compute Depths**

- **Explanation**:
  - The function calls itself recursively for the left child (`root.left`) and the right child (`root.right`) of the current node.
  - `l` stores the depth of the left subtree, and `r` stores the depth of the right subtree.

---

**Code Part 4: Update Diameter**

- **Explanation**:
  - The `nonlocal` keyword is used to modify the `res` variable declared outside the `dfs` function.
  - The diameter at the current node is calculated as `l + r` (the sum of the depths of the left and right subtrees).
  - `res` is updated to the maximum of its current value and the diameter at the current node.

---

**Code Part 5: Return Depth**

- **Explanation**:
  - The function returns the depth of the subtree rooted at the current node.
  - The depth is calculated as `1 + max(l, r)`, where `1` accounts for the current node, and `max(l, r)` gives the maximum depth of its subtrees.

---

**Code Part 6: Initiate DFS and Return Result**

- **Explanation**:
  - The `dfs` function is called with the root node to calculate the diameter of the tree.
  - After the traversal, the value of `res` (the maximum diameter found) is returned as the final result.

---

---

**Other Tree Problem**

**[⭐️ 226. Invert Binary Tree video is available from here](https://youtu.be/0Fy-Lz231UE)**

_Explanation source: [original post](https://leetcode.com/problems/diameter-of-binary-tree/solutions/6750382/)_

```python
class Solution0543_DiameterOfBinaryTree_Approach1:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        res = 0

        def dfs(root):
            if not root:
                return 0

            l = dfs(root.left)
            r = dfs(root.right)

            nonlocal res
            res = max(res, l + r)

            return 1 + max(l, r)

        dfs(root)
        return res
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0543_DiameterOfBinaryTree_Approach2.py`](./Solution0543_DiameterOfBinaryTree_Approach2.py)

#### 📝 Explanation

**Key Idea and Approach**

1. **Definition of Diameter**:
   - The diameter of a tree at a node is the sum of the heights of its left and right subtrees. For each node, this is calculated as:
     diameter at node = left height+ right height

2. **Recursion for Heights**:
   - The height of a node is the maximum depth of its left or right subtree plus 1.
   - As we compute the height recursively for all nodes, we also compute the diameter for each node and track the maximum diameter found.

3. **Algorithm**:
   - Use a helper function to compute the height of the tree recursively.
   - During each recursive call, update a global variable (`max_diameter`) with the maximum diameter found so far.

---

**Algorithm Steps**

1. Define a recursive function `height(node)`:
   - If the node is `null`, return 0.
   - Recursively calculate the height of the left and right children.
   - Update `max_diameter` as the sum of the left and right heights.
   - Return the height of the current node as max(left height, right height) + 1 ).

2. Traverse the tree starting from the root to calculate the height while maintaining the global `max_diameter`.

3. Return the `max_diameter` as the result.

---

**Complexity**

- **Time Complexity**: O(n), where n is the number of nodes in the tree. Each node is visited once.
- **Space Complexity**: O(h), where h is the height of the tree, due to the recursive call stack.

---

**Code Implementation**

**C++**

---

**Java**

---

**Python 3**

---

**Example Walkthrough**

**Example 1**

**Input**:

**Tree Structure**:

**Execution**:
- Start at node 1:
  - Left height: 2 (from subtree rooted at 2)
  - Right height: 1 (from subtree rooted at 3)
  - Update `max_diameter = 2 + 1 = 3`
- Return `3` as the final diameter.

**Output**: `3`

---

**Example 2**

**Input**:

**Tree Structure**:

**Execution**:
- Start at node 1:
  - Left height: 1 (from node 2)
  - Right height: 0
  - Update `max_diameter = 1 + 0 = 1`
- Return `1` as the final diameter.

**Output**: `1`

---

**Edge Cases**

1. Single node tree: Diameter is `0`.
2. Highly unbalanced tree (all nodes on one side): Diameter is `n-1`.

_Explanation source: [original post](https://leetcode.com/problems/diameter-of-binary-tree/solutions/6082466/)_

```python
class Solution0543_DiameterOfBinaryTree_Approach2:
    def diameterOfBinaryTree(self, root: TreeNode) -> int:
        self.max_diameter = 0

        def height(node):
            if not node:
                return 0
            left = height(node.left)
            right = height(node.right)
            self.max_diameter = max(self.max_diameter, left + right)
            return max(left, right) + 1

        height(root)
        return self.max_diameter
```

### 🐍 Python 3: NeetCode Python — [`Solution0543_DiameterOfBinaryTree_Approach3.py`](./Solution0543_DiameterOfBinaryTree_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0543_DiameterOfBinaryTree_Approach3:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        res = 0

        def dfs(root):
            nonlocal res

            if not root:
                return 0
            left = dfs(root.left)
            right = dfs(root.right)
            res = max(res, left + right)

            return 1 + max(left, right)

        dfs(root)
        return res
```
