[← Back to Trees & Tries](../../README.md)

# 🧩 #687 — Longest Univalue Path (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the length of the longest path, where each node in the path has the same value_. This path may or may not pass through the root.

**The length of the path** between two nodes is represented by the number of edges between them.

**Example 1:**

![](../java/images/lc_0687_longest_univalue_path_img1.jpg)
    
    
    **Input:** root = [5,4,5,1,1,null,5]
    **Output:** 2
    **Explanation:** The shown image shows that the longest path of the same value (i.e. 5).
    

**Example 2:**

![](../java/images/lc_0687_longest_univalue_path_img2.jpg)
    
    
    **Input:** root = [1,4,5,4,4,null,5]
    **Output:** 2
    **Explanation:** The shown image shows that the longest path of the same value (i.e. 4).
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-1000 <= Node.val <= 1000`
  * The depth of the tree will not exceed `1000`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0687_LongestUnivaluePath_test.py`](../../../../../../test/python/trees/lc_0687_longest_univalue_path/Solution0687_LongestUnivaluePath_test.py)

### 🐍 Python 1: [Beats 95.43% 🔥] | Beginner Friendly Solution 🚀 | Java, Python, C++, JavaScript — [`Solution0687_LongestUnivaluePath.py`](./Solution0687_LongestUnivaluePath.py)

#### 📝 Explanation

**🧠 Intuition**

To find the **longest path where every node has the same value**, the key is to explore every node and check if its left and right children match its value. If yes, we can extend the path. This is very similar to the diameter of a tree but only allows the path to continue if node values match.

---

**🪜 Approach**

* Traverse the tree in postorder (DFS).
* For each node, calculate the longest same-value path in its left and right subtrees.
* If the child matches the node’s value, include it in the path (extend the arrow).
* The longest path through a node is `leftArrow + rightArrow + 1`, update the global max.
* At the end, return `max - 1` since the path length is in terms of edges, not nodes.

---

**⏱️ Complexity**

* **Time complexity:** $O(n)$ — We visit each node once.
* **Space complexity:** $O(h)$ — Call stack space in recursion (height of the tree).

---

---

**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/longest-univalue-path/solutions/6969205/)_

```python
class Solution0687_LongestUnivaluePath:
    def longestUnivaluePath(self, root):
        self.max = 0

        def dfs(node):
            if not node:
                return 0

            left = dfs(node.left)
            right = dfs(node.right)

            left_arrow = right_arrow = 0
            if node.left and node.left.val == node.val:
                left_arrow = left
            if node.right and node.right.val == node.val:
                right_arrow = right

            self.max = max(self.max, left_arrow + right_arrow + 1)
            return max(left_arrow, right_arrow) + 1

        dfs(root)
        return self.max - 1 if self.max > 0 else 0
```
