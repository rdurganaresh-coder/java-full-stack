[← Back to Trees & Tries](../../README.md)

# 🧩 #111 — Minimum Depth of Binary Tree (Python)

## 📖 Problem Statement

Given a binary tree, find its minimum depth.

The minimum depth is the number of nodes along the shortest path from the root node down to the nearest leaf node.

**Note:** A leaf is a node with no children.

**Example 1:**

![](../java/images/lc_0111_minimum_depth_of_binary_tree_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** root = [2,null,3,null,4,null,5,null,6]
    **Output:** 5
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^5]`.
  * `-1000 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0111_MinimumDepthOfBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0111_minimum_depth_of_binary_tree/Solution0111_MinimumDepthOfBinaryTree_Approach1_test.py) · [`Solution0111_MinimumDepthOfBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0111_minimum_depth_of_binary_tree/Solution0111_MinimumDepthOfBinaryTree_Approach2_test.py)

### 🐍 Python 1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0111_MinimumDepthOfBinaryTree_Approach1.py`](./Solution0111_MinimumDepthOfBinaryTree_Approach1.py)

#### 📝 Explanation

**Intuition**

The **minimum depth** of a binary tree is defined as the number of nodes along the shortest path from the root node down to the nearest leaf node. A leaf node is a node that does not have any children. We can solve this problem using a **Breadth-First Search (BFS)** or a **Depth-First Search (DFS)** approach.

**Key Observations**

- A **leaf node** is a node that has no left or right children.
- The **minimum depth** is the smallest number of edges from the root to a leaf node.

We can use **BFS** (Level-Order Traversal) to find the shortest path to the nearest leaf. This is because BFS explores nodes level by level, and as soon as we find a leaf, we can be sure it's the closest one. The first leaf we encounter in BFS will correspond to the minimum depth.

Alternatively, we can also use **DFS** where we explore the tree from the root to the leaves, keeping track of the current depth. When we encounter a leaf, we check if it's the smallest depth we've encountered so far.

**Approach**

1. **Using BFS** (Optimal for this problem):
    - Start at the root and perform a level-order traversal.
    - For each level, check if the node is a leaf. The first leaf node encountered will be the minimum depth node.
    - This approach ensures that the first leaf node we encounter is at the minimum depth.

2. **Using DFS**:
    - Start from the root and recursively calculate the depth of the left and right subtrees.
    - The depth of a node is `1 + min(depth_of_left_subtree, depth_of_right_subtree)`. If a node has no left or right child, treat the depth of that child as infinite.

**Algorithm Steps**

1. **For BFS**:
    - Initialize a queue with the root node and its depth.
    - Traverse the tree level by level, adding children to the queue.
    - When a leaf node is encountered, return the current depth.

2. **For DFS**:
    - If the node is `null`, return an infinite depth (`infinity`).
    - If the node is a leaf, return depth `1`.
    - Recursively calculate the depth for the left and right subtrees, and return `1 + min(left_depth, right_depth)`.

**Code Implementation:** ( Comments are added for easy to understand )**

**C++ Solution** (using BFS)**

**Java Solution** (using BFS)**

**Python Solution** (using BFS)**

**Example Walkthrough**

**Example 1**

- **Input**: `root = [3,9,20,null,null,15,7]`
- **Output**: `2`
    - The tree looks like:

    - The shortest path to a leaf is from `3 -> 9`, so the minimum depth is `2`.

**Example 2**

- **Input**: `root = [2,null,3,null,4,null,5,null,6]`
- **Output**: `5`
    - The tree is a skewed tree where each node has only a right child.
    - The shortest path to a leaf is `2 -> 3 -> 4 -> 5 -> 6`, so the minimum depth is `5`.

**Time Complexity**

- **Time Complexity**: O(n), where n is the number of nodes in the tree. We visit each node once during the BFS traversal.
- **Space Complexity**: O(n), due to the space required for the queue. In the worst case, the queue can hold all nodes of the tree (e.g., in the case of a skewed tree).

_Explanation source: [original post](https://leetcode.com/problems/minimum-depth-of-binary-tree/solutions/6108825/)_

```python
from collections import deque
class Solution0111_MinimumDepthOfBinaryTree_Approach1:
    def minDepth(self, root: TreeNode) -> int:
        if not root:
            return 0  # If the tree is empty, return depth 0

        queue = deque([(root, 1)])  # Initialize the queue with the root node and depth 1

        while queue:
            node, depth = queue.popleft()

            # If it's a leaf node, return the current depth
            if not node.left and not node.right:
                return depth

            # Add left and right children to the queue, if they exist
            if node.left:
                queue.append((node.left, depth + 1))
            if node.right:
                queue.append((node.right, depth + 1))
```

### 🐍 Python 2: Elegant Python3 Solution 🚀 | Beats 100% 🔥 | Clear Intuition & Explanation — [`Solution0111_MinimumDepthOfBinaryTree_Approach2.py`](./Solution0111_MinimumDepthOfBinaryTree_Approach2.py)

#### 📝 Explanation

[](https://leetcode.com/problems/minimum-depth-of-binary-tree/submissions/1521351300/)

**Intuition**

The minimum depth of a binary tree is the shortest distance from the root node to the nearest leaf node. A Breadth-First Search (BFS) approach is ideal because it explores level by level and stops as soon as the first leaf node is encountered.

**Approach**

1. Use a queue to perform BFS, where each element in the queue stores a node and its current depth.
2. Start by adding the root node to the queue with an initial depth of 1.
3. Process nodes level by level:
   - Remove the front node from the queue.
   - If the node is a leaf (no left or right child), return its depth immediately.
   - Otherwise, add its non-null children to the queue with an incremented depth.
4. The algorithm stops as soon as the first leaf node is found.

**Complexity**

- **Time complexity**:
  The algorithm visits each node exactly once, so the time complexity is linear, `O(N)`, where `n` is the total number of nodes in the tree.

- **Space complexity**:
  The maximum number of nodes stored in the queue at any time is proportional to the width of the tree. Therefore, the space complexity is `O(W)`, where w is the maximum width of the tree.

_Explanation source: [original post](https://leetcode.com/problems/minimum-depth-of-binary-tree/solutions/6332734/)_

```python
class Solution0111_MinimumDepthOfBinaryTree_Approach2:
    def minDepth(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0

        # Initialize the queue with the root node and its depth
        queue = [(root, 1)]

        while queue:
            # Dequeue the first node and its depth
            node, depth = queue.pop(0)

            # If the node is a leaf, return its depth
            if not node.left and not node.right:
                return depth

            # Enqueue the left and right children if they exist
            if node.left:
                queue.append((node.left, depth + 1))
            if node.right:
                queue.append((node.right, depth + 1))
```
