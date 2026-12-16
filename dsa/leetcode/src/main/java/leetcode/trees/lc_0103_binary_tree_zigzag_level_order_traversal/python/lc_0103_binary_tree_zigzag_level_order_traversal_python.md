[← Back to Trees & Tries](../../README.md)

# 🧩 #103 — Binary Tree Zigzag Level Order Traversal (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the zigzag level order traversal of its nodes' values_. (i.e., from left to right, then right to left for the next level and alternate between).

**Example 1:**

![](../java/images/lc_0103_binary_tree_zigzag_level_order_traversal_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [[3],[20,9],[15,7]]
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [[1]]
    

**Example 3:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 2000]`.
  * `-100 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1_test.py`](../../../../../../test/python/trees/lc_0103_binary_tree_zigzag_level_order_traversal/Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1_test.py) · [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2_test.py`](../../../../../../test/python/trees/lc_0103_binary_tree_zigzag_level_order_traversal/Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2_test.py)

### 🐍 Python 1: [Beats 100%🔥] | Using BFS and Deque🌲| Java, Python, C++, JavaScript — [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1.py`](./Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

To perform a zigzag level order traversal of a binary tree, we alternate between left-to-right and right-to-left processing at each level.
Using a **deque** (double-ended queue) allows efficient popping and pushing from both ends to handle the direction change naturally.

---

**🛠️ Approach**

- Use a deque to store nodes of each level.
- Use a boolean flag `reverse` to toggle direction.
- If `reverse == false`:
  - Poll nodes from the **front** of deque, add their children **left → right** to the **back**.
- If `reverse == true`:
  - Poll nodes from the **back**, add their children **right → left** to the **front**.
- Toggle `reverse` after each level.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/solutions/6896289/)_

```python
from collections import deque

class Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1:
    def zigzagLevelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        if not root: return []
        res, dq, reverse = [], deque([root]), False

        while dq:
            level = []
            for _ in range(len(dq)):
                if not reverse:
                    node = dq.popleft()
                    level.append(node.val)
                    if node.left: dq.append(node.left)
                    if node.right: dq.append(node.right)
                else:
                    node = dq.pop()
                    level.append(node.val)
                    if node.right: dq.appendleft(node.right)
                    if node.left: dq.appendleft(node.left)
            res.append(level)
            reverse = not reverse
        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2.py`](./Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2:
    def zigzagLevelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        if root is None:
            return
        result, zigzagDirection = [], 1
        q = [root]
        while q:
            level, queueLength = [], len(q)
            for i in range(queueLength):
                node = q.pop(0)
                level.append(node.val)
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            result.append(level[::zigzagDirection])
            zigzagDirection *= -1
        return result
```
