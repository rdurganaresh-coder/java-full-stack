[← Back to Trees & Tries](../../README.md)

# 🧩 #993 — Cousins in Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree with unique values and the values of two different nodes of the tree `x` and `y`, return `true` _if the nodes corresponding to the values_`x` _and_`y` _in the tree are**cousins** , or _`false` _otherwise._

Two nodes of a binary tree are **cousins** if they have the same depth with different parents.

Note that in a binary tree, the root node is at the depth `0`, and children of each depth `k` node are at the depth `k + 1`.

**Example 1:**

![](../java/images/lc_0993_cousins_in_binary_tree_img1.png)
    
    
    **Input:** root = [1,2,3,4], x = 4, y = 3
    **Output:** false
    

**Example 2:**

![](../java/images/lc_0993_cousins_in_binary_tree_img2.png)
    
    
    **Input:** root = [1,2,3,null,4,null,5], x = 5, y = 4
    **Output:** true
    

**Example 3:**

![](../java/images/lc_0993_cousins_in_binary_tree_img3.png)
    
    
    **Input:** root = [1,2,3,null,4], x = 2, y = 3
    **Output:** false
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 100]`.
  * `1 <= Node.val <= 100`
  * Each node has a **unique** value.
  * `x != y`
  * `x` and `y` are exist in the tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0993_CousinsInBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0993_cousins_in_binary_tree/Solution0993_CousinsInBinaryTree_Approach1_test.py) · [`Solution0993_CousinsInBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0993_cousins_in_binary_tree/Solution0993_CousinsInBinaryTree_Approach2_test.py)

### 🐍 Python 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏 — [`Solution0993_CousinsInBinaryTree_Approach1.py`](./Solution0993_CousinsInBinaryTree_Approach1.py)

#### 📝 Explanation

---

**Intuition**

Two nodes are cousins if:
1. They are on the same level in the tree.
2. They do not share the same parent.

By traversing the tree level-by-level (using BFS), we can check these conditions.

---

**Approach**

1. **Use BFS (Level Order Traversal):**
   - Traverse the tree level by level.
   - Keep track of nodes and their parents at each level.

2. **Check for Cousins:**
   - If `x` and `y` are found on the same level but have different parents, they are cousins.
   - If both nodes are found but have the same parent, they are not cousins.
   - If only one node is found at a level, they are not cousins.

---

**Complexity**

- **Time Complexity:** $$O(n)$$, where $$n$$ is the number of nodes in the tree, since we traverse each node once.
- **Space Complexity:** $$O(w)$$, where $$w$$ is the maximum width of the tree (number of nodes at the largest level), for the queue in BFS.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/cousins-in-binary-tree/solutions/6284666/)_

```python
from collections import deque

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution0993_CousinsInBinaryTree_Approach1:
    def isCousins(self, root: TreeNode, x: int, y: int) -> bool:
        if not root:
            return False

        q = deque([root])

        while q:
            level_size = len(q)
            found_x = found_y = False

            for _ in range(level_size):
                current = q.popleft()

                # Check if x and y are siblings
                if current.left and current.right:
                    if (current.left.val == x and current.right.val == y) or \
                       (current.left.val == y and current.right.val == x):
                        return False

                # Check for x and y at the current level
                if current.left:
                    q.append(current.left)
                    if current.left.val == x:
                        found_x = True
                    if current.left.val == y:
                        found_y = True

                if current.right:
                    q.append(current.right)
                    if current.right.val == x:
                        found_x = True
                    if current.right.val == y:
                        found_y = True

            # If both are found at the same level and not siblings, they are cousins
            if found_x and found_y:
                return True

            # If one is found but not the other, they are not cousins
            if found_x or found_y:
                return False

        return False
```

### 🐍 Python 2: [Beats 100% 🔥] | Easiest Explanation and Code🌳 | Java, Python, C++, JavaScript — [`Solution0993_CousinsInBinaryTree_Approach2.py`](./Solution0993_CousinsInBinaryTree_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

Two nodes are cousins if:
- They are at the same depth.
- They have **different parents**.

To check this:
1. Find levels of both nodes.
2. Ensure they aren't siblings.

---

**🛠️ Approach**

- Use a recursive function to find each node.
- Use a separate function to check if they’re siblings (same parent).
- Another function computes the level of a node using DFS.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(h)$$ where $$h$$ is the height of the tree due to recursion stack

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/cousins-in-binary-tree/solutions/6901974/)_

```python
class Solution0993_CousinsInBinaryTree_Approach2:
    def isCousins(self, root: TreeNode, x: int, y: int) -> bool:
        def findLevelAndParent(node, parent, val, level):
            if not node:
                return None
            if node.val == val:
                return (level, parent)
            return findLevelAndParent(node.left, node, val, level + 1) or \
                   findLevelAndParent(node.right, node, val, level + 1)

        x_level, x_parent = findLevelAndParent(root, None, x, 0)
        y_level, y_parent = findLevelAndParent(root, None, y, 0)
        return x_level == y_level and x_parent != y_parent
```
