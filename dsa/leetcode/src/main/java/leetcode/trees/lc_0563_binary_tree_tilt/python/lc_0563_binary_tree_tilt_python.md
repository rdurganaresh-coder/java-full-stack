[← Back to Trees & Tries](../../README.md)

# 🧩 #563 — Binary Tree Tilt (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the sum of every tree node's**tilt**._

The **tilt** of a tree node is the **absolute difference** between the sum of all left subtree node **values** and all right subtree node **values**. If a node does not have a left child, then the sum of the left subtree node **values** is treated as `0`. The rule is similar if the node does not have a right child.

**Example 1:**

![](../java/images/lc_0563_binary_tree_tilt_img1.jpg)
    
    
    **Input:** root = [1,2,3]
    **Output:** 1
    **Explanation:** 
    Tilt of node 2 : |0-0| = 0 (no children)
    Tilt of node 3 : |0-0| = 0 (no children)
    Tilt of node 1 : |2-3| = 1 (left subtree is just left child, so sum is 2; right subtree is just right child, so sum is 3)
    Sum of every tilt : 0 + 0 + 1 = 1
    

**Example 2:**

![](../java/images/lc_0563_binary_tree_tilt_img2.jpg)
    
    
    **Input:** root = [4,2,9,3,5,null,7]
    **Output:** 15
    **Explanation:** 
    Tilt of node 3 : |0-0| = 0 (no children)
    Tilt of node 5 : |0-0| = 0 (no children)
    Tilt of node 7 : |0-0| = 0 (no children)
    Tilt of node 2 : |3-5| = 2 (left subtree is just left child, so sum is 3; right subtree is just right child, so sum is 5)
    Tilt of node 9 : |0-7| = 7 (no left child, so sum is 0; right subtree is just right child, so sum is 7)
    Tilt of node 4 : |(3+5+2)-(9+7)| = |10-16| = 6 (left subtree values are 3, 5, and 2, which sums to 10; right subtree values are 9 and 7, which sums to 16)
    Sum of every tilt : 0 + 0 + 0 + 2 + 7 + 6 = 15
    

**Example 3:**

![](../java/images/lc_0563_binary_tree_tilt_img3.jpg)
    
    
    **Input:** root = [21,7,14,1,1,2,2,3,3]
    **Output:** 9
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-1000 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0563_BinaryTreeTilt_Approach1_test.py`](../../../../../../test/python/trees/lc_0563_binary_tree_tilt/Solution0563_BinaryTreeTilt_Approach1_test.py) · [`Solution0563_BinaryTreeTilt_Approach2_test.py`](../../../../../../test/python/trees/lc_0563_binary_tree_tilt/Solution0563_BinaryTreeTilt_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0563_BinaryTreeTilt_Approach1.py`](./Solution0563_BinaryTreeTilt_Approach1.py)

```python
class Solution0563_BinaryTreeTilt_Approach1:
    def findTilt(self, root: TreeNode) -> int:
        total_tilt = 0

        def valueSum(node):
            nonlocal total_tilt

            if not node:
                return 0

            left_sum = valueSum(node.left)
            right_sum = valueSum(node.right)
            tilt = abs(left_sum - right_sum)
            total_tilt += tilt

            return left_sum + right_sum + node.val

        valueSum(root)

        return total_tilt
```

### 🐍 Python 2: Python 🔥 || DFS Postorder 🧠 || One Pass 😊 || Beginner Friendly ⛳️ — [`Solution0563_BinaryTreeTilt_Approach2.py`](./Solution0563_BinaryTreeTilt_Approach2.py)

#### 📝 Explanation

**🌳 Binary Tree Tilt**

**💡 Intuition**

For every node in a binary tree, the **tilt** is defined as:

> `|sum(left subtree) - sum(right subtree)|`

So naturally, to calculate the tilt of a node, we must **first know the sum of its left and right subtrees**.
This immediately hints toward a **postorder DFS**, where children are processed before the parent.

---

**🚀 Approach**

1. Use **DFS (postorder traversal)**.
2. For each node:

   * Recursively compute the sum of the left subtree.
   * Recursively compute the sum of the right subtree.
3. Calculate the current node’s tilt using:

   and add it to a global accumulator.
4. Return the **total subtree sum**:

5. After DFS finishes, the accumulated value is the total tree tilt.

This solves the problem in **one traversal** without extra data structures.

---

**⏱️ Complexity**

* **Time Complexity:**

  O(n)

  (Each node is visited exactly once)

* **Space Complexity:**

  O(h)

  where `h` is the height of the tree (DFS recursion stack)

---

**🧠 Code (Python)**

---

**⭐ Final Note**

This is a **classic DFS + postorder** problem and a great example of solving tree problems in **one clean pass**.

Happy coding! 🚀

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-tilt/solutions/7568820/)_

```python
# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution0563_BinaryTreeTilt_Approach2(object):
    def findTilt(self, root):
        self.ans = 0

        def dfs(node):
            if not node:
                return 0

            left_sum = dfs(node.left)
            right_sum = dfs(node.right)

            self.ans += abs(left_sum - right_sum)

            return left_sum + right_sum + node.val

        dfs(root)
        return self.ans
```
