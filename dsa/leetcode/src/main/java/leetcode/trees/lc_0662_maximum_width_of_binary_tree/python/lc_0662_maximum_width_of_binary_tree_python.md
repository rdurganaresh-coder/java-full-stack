[← Back to Trees & Tries](../../README.md)

# 🧩 #662 — Maximum Width of Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the**maximum width** of the given tree_.

The **maximum width** of a tree is the maximum **width** among all levels.

The **width** of one level is defined as the length between the end-nodes (the leftmost and rightmost non-null nodes), where the null nodes between the end-nodes that would be present in a complete binary tree extending down to that level are also counted into the length calculation.

It is **guaranteed** that the answer will in the range of a **32-bit** signed integer.

**Example 1:**

![](../java/images/lc_0662_maximum_width_of_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,3,2,5,3,null,9]
    **Output:** 4
    **Explanation:** The maximum width exists in the third level with length 4 (5,3,null,9).
    

**Example 2:**

![](../java/images/lc_0662_maximum_width_of_binary_tree_img2.jpg)
    
    
    **Input:** root = [1,3,2,5,null,null,9,6,null,7]
    **Output:** 7
    **Explanation:** The maximum width exists in the fourth level with length 7 (6,null,null,null,null,null,7).
    

**Example 3:**

![](../java/images/lc_0662_maximum_width_of_binary_tree_img3.jpg)
    
    
    **Input:** root = [1,3,2,5]
    **Output:** 2
    **Explanation:** The maximum width exists in the second level with length 2 (3,2).
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 3000]`.
  * `-100 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0662_MaximumWidthOfBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0662_maximum_width_of_binary_tree/Solution0662_MaximumWidthOfBinaryTree_Approach1_test.py) · [`Solution0662_MaximumWidthOfBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0662_maximum_width_of_binary_tree/Solution0662_MaximumWidthOfBinaryTree_Approach2_test.py)

### 🐍 Python 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0662_MaximumWidthOfBinaryTree_Approach1.py`](./Solution0662_MaximumWidthOfBinaryTree_Approach1.py)

#### 📝 Explanation

---

**Intuition**

The problem requires finding the **maximum width** of a binary tree. The width of a level is defined as the **distance between the leftmost and rightmost non-null nodes** in that level. Instead of storing all nodes explicitly, we can track their positions using an **indexing system** similar to a **binary heap** representation.

---

**Approach**

1. **Use a Queue for Level Order Traversal**
   - Store each node along with its position index.
   - The position of a node in **zero-based** indexing:
     - Left child: `2 * pos`
     - Right child: `2 * pos + 1`

2. **Track Width at Each Level**
   - At each level, store the **position of the leftmost and rightmost node**.
   - Compute the width as `rightmost - leftmost + 1`.
   - Update `maxWidth` accordingly.

3. **Edge Cases Considered**
   - **Single Node** → Width is `1`.
   - **Sparse Trees** → Ensures gaps in positions don’t affect the width.
   - **Deep Trees** → Handles large trees efficiently using indexing.

---

**Complexity Analysis**

- **Time Complexity**:
  - **O(n)**, since we visit each node once.

- **Space Complexity**:
  - **O(n)** in the worst case (if the tree is skewed, requiring storage for all nodes in memory).

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-width-of-binary-tree/solutions/6408908/)_

```python
from collections import deque

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution0662_MaximumWidthOfBinaryTree_Approach1:
    def widthOfBinaryTree(self, root: TreeNode) -> int:
        if not root:
            return 0

        queue = deque([(root, 0)])
        max_width = 0

        while queue:
            level_size = len(queue)
            level_start = queue[0][1]
            level_end = queue[-1][1]
            max_width = max(max_width, level_end - level_start + 1)

            for _ in range(level_size):
                node, position = queue.popleft()
                if node.left:
                    queue.append((node.left, position * 2))
                if node.right:
                    queue.append((node.right, position * 2 + 1))

        return max_width
```

### 🐍 Python 2: NeetCode Python — [`Solution0662_MaximumWidthOfBinaryTree_Approach2.py`](./Solution0662_MaximumWidthOfBinaryTree_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0662_MaximumWidthOfBinaryTree_Approach2:
    def widthOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        if root is None:
            return 0

        q = [(root, 0)]
        width = 0
        while q:
            leftIndex = q[0][1]
            rightIndex = q[-1][1]
            width = max(width, rightIndex - leftIndex + 1)

            for _ in range(len(q)):
                node, index = q.pop(0)
                if node.left:
                    q.append((node.left, index * 2))
                if node.right:
                    q.append((node.right, index * 2 + 1))
        return width
```
