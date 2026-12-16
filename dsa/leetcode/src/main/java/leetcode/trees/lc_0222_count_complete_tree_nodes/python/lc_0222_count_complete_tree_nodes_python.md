[← Back to Trees & Tries](../../README.md)

# 🧩 #222 — Count Complete Tree Nodes (Python)

## 📖 Problem Statement

Given the `root` of a **complete** binary tree, return the number of the nodes in the tree.

According to **[Wikipedia](http://en.wikipedia.org/wiki/Binary_tree#Types_of_binary_trees)** , every level, except possibly the last, is completely filled in a complete binary tree, and all nodes in the last level are as far left as possible. It can have between `1` and `2^h` nodes inclusive at the last level `h`.

Design an algorithm that runs in less than `O(n)` time complexity.

**Example 1:**

![](../java/images/lc_0222_count_complete_tree_nodes_img1.jpg)
    
    
    **Input:** root = [1,2,3,4,5,6]
    **Output:** 6
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** root = [1]
    **Output:** 1
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 5 * 10^4]`.
  * `0 <= Node.val <= 5 * 10^4`
  * The tree is guaranteed to be **complete**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0222_CountCompleteTreeNodes_Approach1_test.py`](../../../../../../test/python/trees/lc_0222_count_complete_tree_nodes/Solution0222_CountCompleteTreeNodes_Approach1_test.py) · [`Solution0222_CountCompleteTreeNodes_Approach2_test.py`](../../../../../../test/python/trees/lc_0222_count_complete_tree_nodes/Solution0222_CountCompleteTreeNodes_Approach2_test.py)

### 🐍 Python 1: ✅ Three Simple Lines of Code — [`Solution0222_CountCompleteTreeNodes_Approach1.py`](./Solution0222_CountCompleteTreeNodes_Approach1.py)

```python
class Solution0222_CountCompleteTreeNodes_Approach1:
    def countNodes(self, n: Optional[TreeNode]) -> int:
        l,r,h = n,n,0
        while l and r: l,r,h = l.left,r.right,h+1
        return 2**h-1 if l==r else sum(map(self.countNodes,(n.left,n.right)))+1
```

### 🐍 Python 2:  Best Solution for Arrays 🚀 in C++, Python and Java || 100% working — [`Solution0222_CountCompleteTreeNodes_Approach2.py`](./Solution0222_CountCompleteTreeNodes_Approach2.py)

#### 📝 Explanation

**Intuition 🚀**

We are given a **Complete Binary Tree** 🌲. A normal traversal like DFS or BFS would take O(n), but we can do better by using the structure of the tree!

If left and right depths from a node are the same, it's a **perfect binary tree** — we can directly use the formula 🧠
\[
\text{Nodes} = 2^{\text{depth}} - 1
\]

If not, we recursively count nodes in left and right subtrees.

---

**Approach 🛠️**

1. Calculate depth going left and right from the root.
2. If left == right → it's a perfect tree, return \(2^{\text{depth}} - 1\)
3. Otherwise, recurse on left and right subtree and add 1 for the root.

---

**Complexity 📊**

- Time complexity:
  $$O(\log^2 n)$$ ✅
- Space complexity:
  $$O(\log n)$$ (due to recursion stack)

---

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/count-complete-tree-nodes/solutions/6642149/)_

```python
class Solution0222_CountCompleteTreeNodes_Approach2:
    def countNodes(self, root):
        if not root:
            return 0
        r = self.getD(root.left, True) + 1
        l = self.getD(root.right, False) + 1
        if r == l:
            return (1 << r) - 1
        return 1 + self.countNodes(root.left) + self.countNodes(root.right)

    def getD(self, node, left):
        d = 0
        while node:
            node = node.left if left else node.right
            d += 1
        return d
```
