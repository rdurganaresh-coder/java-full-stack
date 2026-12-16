[← Back to Trees & Tries](../../README.md)

# 🧩 #1372 — Longest ZigZag Path in a Binary Tree (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree.

A ZigZag path for a binary tree is defined as follow:

  * Choose **any** node in the binary tree and a direction (right or left).
  * If the current direction is right, move to the right child of the current node; otherwise, move to the left child.
  * Change the direction from right to left or from left to right.
  * Repeat the second and third steps until you can't move in the tree.



Zigzag length is defined as the number of nodes visited - 1. (A single node has a length of 0).

Return _the longest**ZigZag** path contained in that tree_.

**Example 1:**

![](../java/images/lc_1372_longest_zigzag_path_in_a_binary_tree_img1.png)
    
    
    **Input:** root = [1,null,1,1,1,null,null,1,1,null,1,null,null,null,1]
    **Output:** 3
    **Explanation:** Longest ZigZag path in blue nodes (right -> left -> right).
    

**Example 2:**

![](../java/images/lc_1372_longest_zigzag_path_in_a_binary_tree_img2.png)
    
    
    **Input:** root = [1,1,1,null,1,null,null,1,1,null,1]
    **Output:** 4
    **Explanation:** Longest ZigZag path in blue nodes (left -> right -> left -> right).
    

**Example 3:**
    
    
    **Input:** root = [1]
    **Output:** 0
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 5 * 10^4]`.
  * `1 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1372_LongestZigzagPathInABinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1372_longest_zigzag_path_in_a_binary_tree/Solution1372_LongestZigzagPathInABinaryTree_Approach1_test.py) · [`Solution1372_LongestZigzagPathInABinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1372_longest_zigzag_path_in_a_binary_tree/Solution1372_LongestZigzagPathInABinaryTree_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1372_LongestZigzagPathInABinaryTree_Approach1.py`](./Solution1372_LongestZigzagPathInABinaryTree_Approach1.py)

```python
class Solution1372_LongestZigzagPathInABinaryTree_Approach1:
    def longestZigZag(self, root: Optional[TreeNode]) -> int:
        self.pathLength = 0

        def dfs(node, goLeft, steps):
            if node:
                self.pathLength = max(self.pathLength, steps)
                if goLeft:
                    dfs(node.left, False, steps + 1)
                    dfs(node.right, True, 1)
                else:
                    dfs(node.left, False, 1)
                    dfs(node.right, True, steps + 1)

        dfs(root, True, 0)
        return self.pathLength
```

### 🐍 Python 2: Detailed Guide using DFS | O(n) | C++ & others ✔️ — [`Solution1372_LongestZigzagPathInABinaryTree_Approach2.py`](./Solution1372_LongestZigzagPathInABinaryTree_Approach2.py)

#### 📝 Explanation

<!-- # Binary Tree Longest ZigZag Path 🌳 -->

**What's the problem asking?**

Imagine you're a pinball bouncing through a binary tree - but here's the catch: every time you move, you MUST change direction! If you went left last time, you MUST go right next. If you went right, you MUST go left.

The goal: find the longest possible zigzag dance through the tree!

Zigzag length = `number of nodes visited - 1`.

So:
- Just a single node = length `0`.
- One step left = length `1`.
- Left → Right → Left = length `3` nodes visited → length = `2`. ✔️

**Approach**

We’ll do a DFS (depth-first search):
1. Start at root.
2. Try both directions (pretend you’re starting left or right).
3. Recursively track:
    - Current direction (going left or right).
    - Current zigzag length so far.
4. Every time we step, update the global maximum.
5. If we can’t continue, we backtrack.

**Flow**

Let's see this in action with a tree:

Here are some zigzag paths:
- Start at `1`, go left to `2`, then right to `4`, then left to `5` = Length `3`
- Start at `3`, go right to `6`, then left to `7`, then right to `8` = Length `3`

Another example:

Possible ZigZags:
- From `1 → 2 → 4 → 6` (Left → Right → Left) → Length `3`
- From `1 → 3 → 5 → 7` (Right → Right → ❌ invalid, same direction twice) → must restart.
- From `3 → 5 → 7` works partially → Length `2`.

So longest = `3`

**Dry Run**

Take path `1 → 2 → 4 → 6`:
- Start Left from `1` → go left to `2` → Length = `1`.
- Switch direction → go right to `4` → Length = `2`.
- Switch direction → go left to `6` → Length = `3`.
- No more moves. Update `ans = 3`.

**The Big Idea**

Think of it like this: at every node, we can start fresh OR continue an existing zigzag pattern. We need to track:

1. **Current direction** we're supposed to go
2. **Current length** of our zigzag
3. **Maximum length** we've seen so far

**Algorithm Flow**

**Detailed Flow**

**Why this works?**

The key insight is that at every node, we have TWO choices:

1. **Continue the zigzag** - flip direction and increment length
2. **Start a new zigzag** - reset length to 1 but keep exploring

This ensures we don't miss any potential paths!

**Step-by-Step Example**

Let's trace through a simple tree:

**Starting with LEFT direction**

**Complexity Analysis**

**Time Complexity: $$O(n)$$**
- We visit each node exactly twice (once for each starting direction)
- Each visit does constant work
- Total: $$2n = O(n)$$

**Space Complexity: $$O(h)$$** where h is tree height
- Recursion stack depth equals tree height
- In worst case (skewed tree): $$O(n)$$
- In best case (balanced tree): $$O(log n)$$

**Test Cases**

**Test Case 1: Simple Zigzag**

**Test Case 2: Longer Path**

**Test Case 3: Single Node**

<!-- ## The Code 💻

 -->

**Key Insights**

1. **Direction matters**: We must alternate between left and right
2. **Fresh starts**: At every node, we can begin a new zigzag sequence
3. **Global tracking**: We keep track of the maximum across all possible paths
4. **Dual exploration**: Starting with both directions ensures completeness

<!-- The beauty of this solution is that it explores every possible zigzag path while maintaining optimal time complexity! 🚀 -->

_Explanation source: [original post](https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/solutions/7184888/)_

```python
# Definition for a binary tree node.
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution1372_LongestZigzagPathInABinaryTree_Approach2:
    def longestZigZag(self, root: TreeNode) -> int:
        self.ans = 0

        def dfs(node, goLeft, length):
            if not node:
                return
            # update max answer so far
            self.ans = max(self.ans, length)

            if goLeft:
                # if going left now, next must be right
                dfs(node.left, False, length + 1)
                # OR restart fresh on right
                dfs(node.right, True, 1)
            else:
                dfs(node.right, True, length + 1)
                dfs(node.left, False, 1)

        dfs(root, True, 0)   # assume starting left
        dfs(root, False, 0)  # assume starting right
        return self.ans
```
