[← Back to Trees & Tries](../../README.md)

# 🧩 #257 — Binary Tree Paths (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree.

Return all **root-to-leaf** paths __ in **any order**.

A **leaf** is a node with no children.

**Example 1:**

![](../java/images/lc_0257_binary_tree_paths_img1.jpg)
    
    
    **Input:** root = [1,2,3,null,5]
    **Output:** ["1->2->5","1->3"]
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** ["1"]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `-100 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0257_BinaryTreePaths_Approach1_test.py`](../../../../../../test/python/trees/lc_0257_binary_tree_paths/Solution0257_BinaryTreePaths_Approach1_test.py) · [`Solution0257_BinaryTreePaths_Approach2_test.py`](../../../../../../test/python/trees/lc_0257_binary_tree_paths/Solution0257_BinaryTreePaths_Approach2_test.py)

### 🐍 Python 1: 🔥SUPER EASY BEGINNERS 👏 — [`Solution0257_BinaryTreePaths_Approach1.py`](./Solution0257_BinaryTreePaths_Approach1.py)

#### 📝 Explanation

**Please upvote me it would encourage me alot**

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-paths/solutions/6203866/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0257_BinaryTreePaths_Approach1:
    def binaryTreePaths(self, root: Optional[TreeNode]) -> List[str]:
        sol = []

        temp = []
        def dfs(curr):
            if not curr:
                return
            temp.append(str(curr.val))
            if not curr.right and not curr.left:
                sol.append("->".join(temp))

            else:
                dfs(curr.right)
                dfs(curr.left)

            temp.pop()

        dfs(root)
        return sol
```

### 🐍 Python 2: 🛣️Beat 100%🧠Simplest!!🔓Binary Tree Secrets Revealed! 💥🔓 — [`Solution0257_BinaryTreePaths_Approach2.py`](./Solution0257_BinaryTreePaths_Approach2.py)

#### 📝 Explanation

**🌟 All Paths Unlocked! 🛣️🧠 Binary Tree Secrets Revealed! 💥🔓**

**🧠 Intuition**

The goal is to find **all root-to-leaf paths** in a binary tree. Instinctively, we can think of using **DFS (Depth First Search)** 🧭 — explore down to the leaf, record the path, and then backtrack to explore other paths.

**🚀 Approach**

- Use **recursive DFS traversal**.
- Maintain a dynamic list `path[]` to build the current path from root to any node.
- On reaching a **leaf node**, convert the current path list into a string using `"->".join()` and store it in the answer list.
- **Backtrack** after each recursive call to explore alternate paths.

**🔍 Visualization**

Given a tree like:

Paths would be:
- `"1->2->5"`
- `"1->3"`

➡️ We go all the way to the leaves and build strings along the path! 🧵

**📊 Complexity**

- **Time complexity:** $$O(n)$$ — Each node is visited once.
- **Space complexity:** $$O(h)$$ — Due to recursion stack, where \( h \) is the height of the tree.

---

**🧑‍💻 Code**

**🌟 Explore every path like a maze champion! 🧩🌲 Keep going till the end, then trace back and explore again!**

---

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-paths/solutions/6652652/)_

```python
class Solution0257_BinaryTreePaths_Approach2:
    def binaryTreePaths(self, root: Optional[TreeNode]) -> List[str]:
        path = []
        ans = []

        def func(root):
            if not root:
                return
            path.append(str(root.val))
            if not root.left and not root.right:
                ans.append("->".join(path))
            else:
                func(root.left)
                func(root.right)
            path.pop()

        func(root)
        return ans
```
