[← Back to Trees & Tries](../../README.md)

# 🧩 #129 — Sum Root to Leaf Numbers (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree containing digits from `0` to `9` only.

Each root-to-leaf path in the tree represents a number.

  * For example, the root-to-leaf path `1 -> 2 -> 3` represents the number `123`.



Return _the total sum of all root-to-leaf numbers_. Test cases are generated so that the answer will fit in a **32-bit** integer.

A **leaf** node is a node with no children.

**Example 1:**

![](../java/images/lc_0129_sum_root_to_leaf_numbers_img1.jpg)
    
    
    **Input:** root = [1,2,3]
    **Output:** 25
    **Explanation:**
    The root-to-leaf path 1->2 represents the number 12.
    The root-to-leaf path 1->3 represents the number 13.
    Therefore, sum = 12 + 13 = 25.
    

**Example 2:**

![](../java/images/lc_0129_sum_root_to_leaf_numbers_img2.jpg)
    
    
    **Input:** root = [4,9,0,5,1]
    **Output:** 1026
    **Explanation:**
    The root-to-leaf path 4->9->5 represents the number 495.
    The root-to-leaf path 4->9->1 represents the number 491.
    The root-to-leaf path 4->0 represents the number 40.
    Therefore, sum = 495 + 491 + 40 = 1026.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `0 <= Node.val <= 9`
  * The depth of the tree will not exceed `10`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0129_SumRootToLeafNumbers_Approach1_test.py`](../../../../../../test/python/trees/lc_0129_sum_root_to_leaf_numbers/Solution0129_SumRootToLeafNumbers_Approach1_test.py) · [`Solution0129_SumRootToLeafNumbers_Approach2_test.py`](../../../../../../test/python/trees/lc_0129_sum_root_to_leaf_numbers/Solution0129_SumRootToLeafNumbers_Approach2_test.py)

### 🐍 Python 1: [Beats 100%🔥] | Easiest Explanation and Code🌲| Java, Python, C++, JavaScript — [`Solution0129_SumRootToLeafNumbers_Approach1.py`](./Solution0129_SumRootToLeafNumbers_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

Every root-to-leaf path in the tree forms a number by concatenating the node values. For example, the path 1 → 2 → 3 becomes 123.

We want to **traverse all root-to-leaf paths** and compute the number formed by each path, then return their **sum**.

---

**🛠️ Approach**

* We use **DFS** to traverse the tree.
* At each step, we build the path by multiplying the previous path by 10 and adding the current node's value.
* If we reach a **leaf node**, we add the path value to a global sum.
* Recursively do this for left and right subtrees.

---

**🧮 Complexity**

* **Time Complexity:** $O(n)$ – visit each node once
* **Space Complexity:** $O(h)$ – recursion stack, where *h* is the height of the tree

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/sum-root-to-leaf-numbers/solutions/6965919/)_

```python
class Solution0129_SumRootToLeafNumbers_Approach1:
    def sumNumbers(self, root: Optional[TreeNode]) -> int:
        def dfs(node, path):
            if not node:
                return 0
            path = path * 10 + node.val
            if not node.left and not node.right:
                return path
            return dfs(node.left, path) + dfs(node.right, path)

        return dfs(root, 0)
```

### 🐍 Python 2: Easy Python3 || Java || easy solution ||100 ms — [`Solution0129_SumRootToLeafNumbers_Approach2.py`](./Solution0129_SumRootToLeafNumbers_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-root-to-leaf-numbers/solutions/6599143/)_

```python
# Definition for a binary tree node.
#class TreeNode:
#    def __init__(self, x):
#        self.val = x
#        self.left = None
#        self.right = None

class Solution0129_SumRootToLeafNumbers_Approach2:
    def getresult(self, root, result, tempresult):
        if root is None:
            return
        tempresult = tempresult * 10 + root.val
        if root.left is None and root.right is None:
            result[0] += tempresult
            return
        self.getresult(root.left, result, tempresult)
        self.getresult(root.right, result, tempresult)

    def sumNumbers(self, root):
        result = [0]  # Using a list to hold the result as a mutable object
        tempresult = 0
        self.getresult(root, result, tempresult)
        return result[0]
```
