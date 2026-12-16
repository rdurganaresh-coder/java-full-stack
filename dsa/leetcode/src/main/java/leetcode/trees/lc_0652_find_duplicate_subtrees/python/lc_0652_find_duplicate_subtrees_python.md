[← Back to Trees & Tries](../../README.md)

# 🧩 #652 — Find Duplicate Subtrees (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return all **duplicate subtrees**.

For each kind of duplicate subtrees, you only need to return the root node of any **one** of them.

Two trees are **duplicate** if they have the **same structure** with the **same node values**.

**Example 1:**

![](../java/images/lc_0652_find_duplicate_subtrees_img1.jpg)
    
    
    **Input:** root = [1,2,3,4,null,2,4,null,null,4]
    **Output:** [[2,4],[4]]
    

**Example 2:**

![](../java/images/lc_0652_find_duplicate_subtrees_img2.jpg)
    
    
    **Input:** root = [2,1,1]
    **Output:** [[1]]
    

**Example 3:**

![](../java/images/lc_0652_find_duplicate_subtrees_img3.jpg)
    
    
    **Input:** root = [2,2,2,3,null,3,null]
    **Output:** [[2,3],[3]]
    

**Constraints:**

  * The number of the nodes in the tree will be in the range `[1, 5000]`
  * `-200 <= Node.val <= 200`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0652_FindDuplicateSubtrees_test.py`](../../../../../../test/python/trees/lc_0652_find_duplicate_subtrees/Solution0652_FindDuplicateSubtrees_test.py)

### 🐍 Python 1: 🌲Find Duplicate Subtrees | Postorder DFS, Tree Serialization & HashMap Explained — [`Solution0652_FindDuplicateSubtrees.py`](./Solution0652_FindDuplicateSubtrees.py)

#### 📝 Explanation

**Intuition**

Two subtrees are duplicates if they have the same structure and node values.

We can serialize each subtree into a unique string containing the root value, left subtree, and right subtree. A `HashMap` tracks how many times each serialization appears. When a serialization appears for the second time, we add that subtree's root to the answer.

**Approach**

1. Use postorder DFS to process the left and right subtrees before the current node.
2. Serialize each subtree using its root value and the serializations of its children. Use `"N"` to represent a null node.
3. Store each serialization's frequency in a `HashMap`.
4. If a serialization appears for the second time, add the current node to the answer list.
5. Return the list containing the roots of all duplicate subtrees.

**Complexity**

- **Time Complexity:** \(O(n^2)\) in the worst case because building and hashing subtree strings can take up to \(O(n)\) per node.
- **Space Complexity:** \(O(n^2)\) in the worst case for storing subtree serializations, plus the recursion stack.

_Explanation source: [original post](https://leetcode.com/problems/find-duplicate-subtrees/solutions/8581941/)_

```python
class Solution0652_FindDuplicateSubtrees:
    def findDuplicateSubtrees(self, root):
        from collections import defaultdict

        freq = defaultdict(int)
        ans = []

        def helper(node):
            if node is None:
                return "N"

            s = (str(node.val) + "," +
                 helper(node.left) + "," +
                 helper(node.right))

            if freq[s] == 1:
                ans.append(node)

            freq[s] += 1

            return s

        helper(root)
        return ans
```
