[← Back to Trees & Tries](../../README.md)

# 🧩 #814 — Binary Tree Pruning (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the same tree where every subtree (of the given tree) not containing a_`1` _has been removed_.

A subtree of a node `node` is `node` plus every node that is a descendant of `node`.

**Example 1:**

![](../java/images/lc_0814_binary_tree_pruning_img1.png)
    
    
    **Input:** root = [1,null,0,0,1]
    **Output:** [1,null,0,null,1]
    **Explanation:** 
    Only the red nodes satisfy the property "every subtree not containing a 1".
    The diagram on the right represents the answer.
    

**Example 2:**

![](../java/images/lc_0814_binary_tree_pruning_img2.png)
    
    
    **Input:** root = [1,0,1,0,0,0,1]
    **Output:** [1,null,1,null,1]
    

**Example 3:**

![](../java/images/lc_0814_binary_tree_pruning_img3.png)
    
    
    **Input:** root = [1,1,0,1,1,0,1,0]
    **Output:** [1,1,0,1,1,null,1]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 200]`.
  * `Node.val` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0814_BinaryTreePruning_Approach1_test.py`](../../../../../../test/python/trees/lc_0814_binary_tree_pruning/Solution0814_BinaryTreePruning_Approach1_test.py) · [`Solution0814_BinaryTreePruning_Approach2_test.py`](../../../../../../test/python/trees/lc_0814_binary_tree_pruning/Solution0814_BinaryTreePruning_Approach2_test.py)

### 🐍 Python 1: 🌴Binary Tree Pruning | Postorder DFS Explained with Visualization — [`Solution0814_BinaryTreePruning_Approach1.py`](./Solution0814_BinaryTreePruning_Approach1.py)

#### 📝 Explanation

**Intuition**

We need to remove every subtree that does not contain the value `1`. Using postorder DFS, we process the left and right subtrees before checking the current node.

If a node has value `0` and both its children are `null` after pruning, it can also be removed.

**Approach**

1. Use postorder DFS to recursively process the left and right subtrees first.
2. Update `root.left` and `root.right` with the pruned subtrees.
3. If the current node has value `0` and both children are `null`, return `null` to remove it.
4. Otherwise, return the current node.
5. The final tree contains only nodes that belong to a subtree containing at least one `1`.

**Complexity**

- **Time Complexity:** \(O(n)\), where \(n\) is the number of nodes, because each node is visited once.
- **Space Complexity:** \(O(h)\), where \(h\) is the height of the tree, due to the recursion stack. In the worst case, it is \(O(n)\).

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-pruning/solutions/8579084/)_

```python
class Solution0814_BinaryTreePruning_Approach1:
    def pruneTree(self, root):
        if root is None:
            return None

        root.left = self.pruneTree(root.left)
        root.right = self.pruneTree(root.right)

        if (root.val == 0 and
            root.left is None and
            root.right is None):
            return None

        return root
```

### 🐍 Python 2: Python | Recursive Postorder — [`Solution0814_BinaryTreePruning_Approach2.py`](./Solution0814_BinaryTreePruning_Approach2.py)

```python
class Solution0814_BinaryTreePruning_Approach2:

    def pruneTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:

        if root is None:

            return None


        if self.pruneTree(root.left) is None:

            root.left = None

        if self.pruneTree(root.right) is None:

            root.right = None


        if root.val != 1 and root.left is None and root.right is None:

            root = None


        return root
```
