[← Back to Trees & Tries](../../README.md)

# 🧩 #113 — Path Sum II (Python)

## 📖 Problem Statement

Given the `root` of a binary tree and an integer `targetSum`, return _all**root-to-leaf** paths where the sum of the node values in the path equals _`targetSum` _. Each path should be returned as a list of the node**values** , not node references_.

A **root-to-leaf** path is a path starting from the root and ending at any leaf node. A **leaf** is a node with no children.

**Example 1:**

![](../java/images/lc_0113_path_sum_ii_img1.jpg)
    
    
    **Input:** root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
    **Output:** [[5,4,11,2],[5,8,4,5]]
    **Explanation:** There are two paths whose sum equals targetSum:
    5 + 4 + 11 + 2 = 22
    5 + 8 + 4 + 5 = 22
    

**Example 2:**

![](../java/images/lc_0113_path_sum_ii_img2.jpg)
    
    
    **Input:** root = [1,2,3], targetSum = 5
    **Output:** []
    

**Example 3:**
    
    
    **Input:** root = [1,2], targetSum = 0
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 5000]`.
  * `-1000 <= Node.val <= 1000`
  * `-1000 <= targetSum <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0113_PathSumIi_test.py`](../../../../../../test/python/trees/lc_0113_path_sum_ii/Solution0113_PathSumIi_test.py)

### 🐍 Python 1: [Beats 99.82%🔥] | Very Easy using DFS🚀| Java, Python, C++, JavaScript — [`Solution0113_PathSumIi.py`](./Solution0113_PathSumIi.py)

#### 📝 Explanation

**💡 Intuition**

We're finding **all paths** from root to leaf where the sum equals the target.
Use DFS with backtracking to explore each path and track the sum as we go down.

---

**🛠️ Approach**

- Use **recursive DFS**.
- Maintain:
  - `curSum` → sum along current path
  - `currentPath` → current nodes in path
- If a leaf node is reached and sum equals target → add to output.
- Backtrack by removing the last node after recursive calls.

---

**⏱️ Complexity**

- **Time:** $$O(n)$$
- **Space:** $$O(h)$$ (height of the tree)

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/path-sum-ii/solutions/6933884/)_

```python
class Solution0113_PathSumIi:
    def pathSum(self, root: Optional[TreeNode], targetSum: int) -> List[List[int]]:
        res = []
        def dfs(node, path, curSum):
            if not node: return
            curSum += node.val
            path.append(node.val)
            if not node.left and not node.right and curSum == targetSum:
                res.append(path[:])
            dfs(node.left, path, curSum)
            dfs(node.right, path, curSum)
            path.pop()
        dfs(root, [], 0)
        return res
```
