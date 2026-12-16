[← Back to Trees & Tries](../../README.md)

# 🧩 #623 — Add One Row to Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree and two integers `val` and `depth`, add a row of nodes with value `val` at the given depth `depth`.

Note that the `root` node is at depth `1`.

The adding rule is:

  * Given the integer `depth`, for each not null tree node `cur` at the depth `depth - 1`, create two tree nodes with value `val` as `cur`'s left subtree root and right subtree root.
  * `cur`'s original left subtree should be the left subtree of the new left subtree root.
  * `cur`'s original right subtree should be the right subtree of the new right subtree root.
  * If `depth == 1` that means there is no depth `depth - 1` at all, then create a tree node with value `val` as the new root of the whole original tree, and the original tree is the new root's left subtree.



**Example 1:**

![](../java/images/lc_0623_add_one_row_to_tree_img1.jpg)
    
    
    **Input:** root = [4,2,6,3,1,5], val = 1, depth = 2
    **Output:** [4,1,1,2,null,null,6,3,1,5]
    

**Example 2:**

![](../java/images/lc_0623_add_one_row_to_tree_img2.jpg)
    
    
    **Input:** root = [4,2,null,3,1], val = 1, depth = 3
    **Output:** [4,2,null,1,1,3,null,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * The depth of the tree is in the range `[1, 10^4]`.
  * `-100 <= Node.val <= 100`
  * `-10^5 <= val <= 10^5`
  * `1 <= depth <= the depth of tree + 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0623_AddOneRowToTree_test.py`](../../../../../../test/python/trees/lc_0623_add_one_row_to_tree/Solution0623_AddOneRowToTree_test.py)

### 🐍 Python 1: 🌴Add One Row to Tree | DFS Recursion, Step-by-Step Tree Visualization — [`Solution0623_AddOneRowToTree.py`](./Solution0623_AddOneRowToTree.py)

#### 📝 Explanation

**Intuition**

We need to insert a new row of nodes at the given depth without losing any existing subtrees. Using DFS, we reach the level just above the target depth and insert new nodes between each existing node and its children.

**Approach**

1. If `depth == 1`, create a new root with the given value and attach the original tree as its left child.
2. Otherwise, use DFS to reach the level just above the target depth (`depth - 1`).
3. Create two new nodes with the given value for each node at that level.
4. Attach the original left subtree to the new left node's left child and the original right subtree to the new right node's right child.
5. Return the root of the modified tree.

**Complexity**

- **Time Complexity:** \(O(n)\), where \(n\) is the number of nodes, because DFS may visit every node.
- **Space Complexity:** \(O(h)\), where \(h\) is the height of the tree, due to the recursion stack. In the worst case, it is \(O(n)\).

_Explanation source: [original post](https://leetcode.com/problems/add-one-row-to-tree/solutions/8579094/)_

```python
class Solution0623_AddOneRowToTree:
    def addOneRow(self, root, val, depth):
        if depth == 1:
            new_root = TreeNode(val)
            new_root.left = root
            return new_root

        def helper(node, level):
            if node is None:
                return None

            if level == depth - 1:
                left = node.left
                right = node.right

                node.left = TreeNode(val)
                node.right = TreeNode(val)

                node.left.left = left
                node.right.right = right
                return node

            node.left = helper(node.left, level + 1)
            node.right = helper(node.right, level + 1)

            return node

        return helper(root, 1)
```
