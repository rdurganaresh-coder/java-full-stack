[← Back to Trees & Tries](../../README.md)

# 🧩 #1123 — Lowest Common Ancestor of Deepest Leaves (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the lowest common ancestor of its deepest leaves_.

Recall that:

  * The node of a binary tree is a leaf if and only if it has no children
  * The depth of the root of the tree is `0`. if the depth of a node is `d`, the depth of each of its children is `d + 1`.
  * The lowest common ancestor of a set `S` of nodes, is the node `A` with the largest depth such that every node in `S` is in the subtree with root `A`.



**Example 1:**

![](../java/images/lc_1123_lowest_common_ancestor_of_deepest_leaves_img1.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4]
    **Output:** [2,7,4]
    **Explanation:** We return the node with value 2, colored in yellow in the diagram.
    The nodes coloured in blue are the deepest leaf-nodes of the tree.
    Note that nodes 6, 0, and 8 are also leaf nodes, but the depth of them is 2, but the depth of nodes 7 and 4 is 3.

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [1]
    **Explanation:** The root is the deepest node in the tree, and it's the lca of itself.
    

**Example 3:**
    
    
    **Input:** root = [0,1,3,null,2]
    **Output:** [2]
    **Explanation:** The deepest leaf node in the tree is 2, the lca of one node is itself.
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[1, 1000]`.
  * `0 <= Node.val <= 1000`
  * The values of the nodes in the tree are **unique**.



**Note:** This question is the same as 865: <https://leetcode.com/problems/smallest-subtree-with-all-the-deepest-nodes/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1_test.py`](../../../../../../test/python/trees/lc_1123_lowest_common_ancestor_of_deepest_leaves/Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1_test.py) · [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2_test.py`](../../../../../../test/python/trees/lc_1123_lowest_common_ancestor_of_deepest_leaves/Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2_test.py) · [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3_test.py`](../../../../../../test/python/trees/lc_1123_lowest_common_ancestor_of_deepest_leaves/Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1.py`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1.py)

```python
class Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1:
    def lcaDeepestLeaves(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        def dfs(root):
            if not root:
                return 0, None

            left = dfs(root.left)
            right = dfs(root.right)

            if left[0] > right[0]:
                return left[0] + 1, left[1]
            if left[0] < right[0]:
                return right[0] + 1, right[1]
            return left[0] + 1, root

        return dfs(root)[1]
```

### 🐍 Python 2: Optimal LCA of Deepest Leaves via Post-Order DFS | Clean & Intuitive Python Solution (O(N)) — [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2.py`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is to find the Lowest Common Ancestor (LCA) of the deepest leaves in a binary tree.
Deepest leaves are the nodes that are farthest from the root.
The LCA of these deepest leaves is the lowest node that has all the deepest leaves as descendants.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Use a recursive post-order traversal.
- For each node, we calculate the depth of its left and right subtrees.
 - If both depths are equal, current node is the LCA.
 - If left is deeper, recurse into left.
 - If right is deeper, recurse into right.
- Return a tuple of (LCA node, depth of subtree).
**Complexity**

**Time Complexity: O(N)**

- Each node is visited once → linear time with respect to number of nodes
**Space Complexity: O(H)**

- H is the height of the tree → due to recursive stack space
- Worst case (skewed tree) → O(N), Best case (balanced) → O(log N)

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/solutions/6612833/)_

```python
class Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach2(object):
    def lcaDeepestLeaves(self, root):
        """
        :type root: Optional[TreeNode]
        :rtype: Optional[TreeNode]
        """
        def dfs(node, depth):
            if not node:
                # If node is None, return (None, current depth)
                return (None, depth)

            # Recursively traverse left and right children
            left_lca, left_depth = dfs(node.left, depth + 1)
            right_lca, right_depth = dfs(node.right, depth + 1)

            if left_depth > right_depth:
                # Left subtree is deeper → propagate its LCA and depth upward
                return (left_lca, left_depth)
            elif right_depth > left_depth:
                # Right subtree is deeper → propagate its LCA and depth upward
                return (right_lca, right_depth)
            else:
                # Both subtrees are at the same depth → current node is LCA
                return (node, left_depth)

        # Start recursive DFS from the root at depth 0
        lca_node, _ = dfs(root, 0)
        return lca_node
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3.py`](./Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3.py)

#### 📝 Explanation

----

---

**Intuition**

The idea is to find the **deepest leaves** of a binary tree and then compute their **lowest common ancestor (LCA)**. Since the deepest nodes may be in different subtrees, we need to compare the depth of left and right subtrees recursively.

**Approach**

We use a **recursive helper function** that returns two values for each subtree:
- The **maximum depth** of that subtree.
- The **LCA** of the deepest leaves found in that subtree.

**Algorithm**

1. Traverse the tree recursively.
2. At each node, compute the depth and LCA of the left and right subtrees.
3. If the depths are equal, the current node is the LCA.
4. Otherwise, return the LCA from the deeper subtree.
5. The final result is the LCA from the root node.

**Complexity**

- **Time complexity:** $$O(n)$$
  Every node is visited once in a post-order traversal.

- **Space complexity:** $$O(h)$$
  Where \( h \) is the height of the tree due to recursive call stack (worst case \( O(n) \) for skewed trees).

---

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/solutions/6613799/)_

```python
class Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3:
    def lcaDeepestLeaves(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        def helper(node):
            if not node:
                return (0, None)
            l_depth, l_lca = helper(node.left)
            r_depth, r_lca = helper(node.right)
            if l_depth == r_depth:
                return (l_depth + 1, node)
            elif l_depth > r_depth:
                return (l_depth + 1, l_lca)
            else:
                return (r_depth + 1, r_lca)

        return helper(root)[1]
```
