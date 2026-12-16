[← Back to Trees & Tries](../../README.md)

# 🧩 #337 — House Robber III (Python)

## 📖 Problem Statement

The thief has found himself a new place for his thievery again. There is only one entrance to this area, called `root`.

Besides the `root`, each house has one and only one parent house. After a tour, the smart thief realized that all houses in this place form a binary tree. It will automatically contact the police if **two directly-linked houses were broken into on the same night**.

Given the `root` of the binary tree, return _the maximum amount of money the thief can rob**without alerting the police**_.

**Example 1:**

![](../java/images/lc_0337_house_robber_iii_img1.jpg)
    
    
    **Input:** root = [3,2,3,null,3,null,1]
    **Output:** 7
    **Explanation:** Maximum amount of money the thief can rob = 3 + 3 + 1 = 7.
    

**Example 2:**

![](../java/images/lc_0337_house_robber_iii_img2.jpg)
    
    
    **Input:** root = [3,4,5,1,3,null,1]
    **Output:** 9
    **Explanation:** Maximum amount of money the thief can rob = 4 + 5 = 9.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `0 <= Node.val <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0337_HouseRobberIii_test.py`](../../../../../../test/python/trees/lc_0337_house_robber_iii/Solution0337_HouseRobberIii_test.py)

### 🐍 Python 1: Python3 | Recursive DFS | Dynamic Programming🔥 — [`Solution0337_HouseRobberIii.py`](./Solution0337_HouseRobberIii.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used recursive DFS with post-order traversal to solve this problem. I realized from this problem, that in-order, pre-order, post-order are all just general structure of the code. What it really means for example in this case:
`traverse through one branch(left) -> traverse through the other branch (right) -> do calculation`

The calculation we do for this problem is check which one we want to rob. If we rob the current, we can't rob its children. If we skip the current, we can choose the children we would like to rob. So we're really trying to maximize our profit by robbing the right houses.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(h)$$ h=height of the tree

_Explanation source: [original post](https://leetcode.com/problems/house-robber-iii/solutions/7278203/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0337_HouseRobberIii:
    def rob(self, root: Optional[TreeNode]) -> int:
        def dfs(curr):
            if curr is None:
                return 0, 0

            left = dfs(curr.left)
            right = dfs(curr.right)

            rob = curr.val + left[1] + right[1]  # Rob now means can't rob its children.
            skip = max(left[0], left[1]) + max(right[0], right[1])

            return rob, skip
        return max(dfs(root))
```
