[← Back to Trees & Tries](../../README.md)

# 🧩 #513 — Find Bottom Left Tree Value (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree.

Return the **leftmost** value in the **last** row of the tree.

**Example 1:**

![](../java/images/lc_0513_find_bottom_left_tree_value_img1.jpg)
    
    
    **Input:** root = [2,1,3]
    **Output:** 1
    **Explanation:** The last row is [1,3], so the leftmost value is 1.
    

**Example 2:**

![](../java/images/lc_0513_find_bottom_left_tree_value_img2.jpg)
    
    
    **Input:** root = [1,2,3,4,null,5,6,null,null,7]
    **Output:** 7
    **Explanation:** The last row contains only the node 7.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-2^31 <= Node.val <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0513_FindBottomLeftTreeValue_Approach1_test.py`](../../../../../../test/python/trees/lc_0513_find_bottom_left_tree_value/Solution0513_FindBottomLeftTreeValue_Approach1_test.py) · [`Solution0513_FindBottomLeftTreeValue_Approach2_test.py`](../../../../../../test/python/trees/lc_0513_find_bottom_left_tree_value/Solution0513_FindBottomLeftTreeValue_Approach2_test.py) · [`Solution0513_FindBottomLeftTreeValue_Approach3_test.py`](../../../../../../test/python/trees/lc_0513_find_bottom_left_tree_value/Solution0513_FindBottomLeftTreeValue_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0513_FindBottomLeftTreeValue_Approach1.py`](./Solution0513_FindBottomLeftTreeValue_Approach1.py)

```python
class Solution0513_FindBottomLeftTreeValue_Approach1:
    def findBottomLeftValue(self, root: Optional[TreeNode]) -> int:
        self.maxDepth = -1
        self.bottomLeftValue = 0
        self.dfs(root, 0)
        return self.bottomLeftValue

    def dfs(self, current: TreeNode, depth: int):
        if not current:
            return

        if depth > self.maxDepth:  # If true, we discovered a new level
            self.maxDepth = depth
            self.bottomLeftValue = current.val

        self.dfs(current.left, depth + 1)
        self.dfs(current.right, depth + 1)
        return
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0513_FindBottomLeftTreeValue_Approach2.py`](./Solution0513_FindBottomLeftTreeValue_Approach2.py)

```python
class Solution0513_FindBottomLeftTreeValue_Approach2:
    def findBottomLeftValue(self, root):
        queue = deque()
        current = root
        queue.append(current)

        while queue:
            current = queue.popleft()

            if current.right:
                queue.append(current.right)

            if current.left:
                queue.append(current.left)

        return current.val
```

### 🐍 Python 3: NeetCode Python — [`Solution0513_FindBottomLeftTreeValue_Approach3.py`](./Solution0513_FindBottomLeftTreeValue_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
# Iterative
class Solution0513_FindBottomLeftTreeValue_Approach3:
    def findBottomLeftValue(self, root: Optional[TreeNode]) -> int:

        res = []
        q = deque()
        q.append(root)
        while q:
            qlen = len(q)
            level = []
            for i in range(qlen):
                node = q.popleft()
                if node:
                    q.append(node.left)
                    q.append(node.right)
                    level.append(node.val)
            if level:
                res.append(level)
        return res[-1][0]
      
# recursive
class Solution0513_FindBottomLeftTreeValue_Approach3:
    def findBottomLeftValue(self, root: Optional[TreeNode]) -> int:
        max_height = -1
        res = -1
        def dfs(root, depth):
            nonlocal max_height, res
            if not root:
                return
            if depth > max_height:
                max_height = max(depth, max_height)
                res = root.val
            dfs(root.left, depth + 1)
            dfs(root.right, depth + 1)
        
        dfs(root, 0)
        return res
```
