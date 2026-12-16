[← Back to Trees & Tries](../../README.md)

# 🧩 #107 — Binary Tree Level Order Traversal II (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the bottom-up level order traversal of its nodes' values_. (i.e., from left to right, level by level from leaf to root).

**Example 1:**

![](../java/images/lc_0107_binary_tree_level_order_traversal_ii_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [[15,7],[9,20],[3]]
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [[1]]
    

**Example 3:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 2000]`.
  * `-1000 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0107_BinaryTreeLevelOrderTraversalIi_test.py`](../../../../../../test/python/trees/lc_0107_binary_tree_level_order_traversal_ii/Solution0107_BinaryTreeLevelOrderTraversalIi_test.py)

### 🐍 Python 1: [Beats 92%🔥] | Using BFS🌳⬇️ | Java, Python, C++, JavaScript — [`Solution0107_BinaryTreeLevelOrderTraversalIi.py`](./Solution0107_BinaryTreeLevelOrderTraversalIi.py)

#### 📝 Explanation

**💡 Intuition**

In normal level order traversal, we collect nodes level by level from top to bottom.
In this problem, we want to collect levels **from bottom to top**, which means we need to reverse the order.
Instead of reversing at the end, we can **insert each level at the beginning** of the result list.

---

**🛠️ Approach**

- Perform a standard BFS using a queue.
- For each level:
  - Traverse all nodes at that level.
  - Store values in a list.
- Instead of appending to the result, **insert each level at index 0** to build the bottom-up order directly.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/solutions/6894527/)_

```python
from collections import deque

class Solution0107_BinaryTreeLevelOrderTraversalIi:
    def levelOrderBottom(self, root: Optional[TreeNode]) -> List[List[int]]:
        if not root: return []
        res = deque()
        queue = deque([root])

        while queue:
            level = []
            for _ in range(len(queue)):
                node = queue.popleft()
                level.append(node.val)
                if node.left: queue.append(node.left)
                if node.right: queue.append(node.right)
            res.appendleft(level)

        return list(res)
```
