[← Back to Trees & Tries](../../README.md)

# 🧩 #1932 — Merge BSTs to Create Single BST (Python)

## 📖 Problem Statement

You are given `n` **BST (binary search tree) root nodes** for `n` separate BSTs stored in an array `trees` (**0-indexed**). Each BST in `trees` has **at most 3 nodes** , and no two roots have the same value. In one operation, you can:

  * Select two **distinct** indices `i` and `j` such that the value stored at one of the **leaves** of `trees[i]` is equal to the **root value** of `trees[j]`.
  * Replace the leaf node in `trees[i]` with `trees[j]`.
  * Remove `trees[j]` from `trees`.



Return _the**root** of the resulting BST if it is possible to form a valid BST after performing _`n - 1` _operations, or_ __`null` _if it is impossible to create a valid BST_.

A BST (binary search tree) is a binary tree where each node satisfies the following property:

  * Every node in the node's left subtree has a value **strictly less** than the node's value.
  * Every node in the node's right subtree has a value **strictly greater** than the node's value.



A leaf is a node that has no children.

**Example 1:**

![](../java/images/lc_1932_merge_bsts_to_create_single_bst_img1.png)
    
    
    **Input:** trees = [[2,1],[3,2,5],[5,4]]
    **Output:** [3,2,5,1,null,4]
    **Explanation:**
    In the first operation, pick i=1 and j=0, and merge trees[0] into trees[1].
    Delete trees[0], so trees = [[3,2,5,1],[5,4]].
    ![](../java/images/lc_1932_merge_bsts_to_create_single_bst_img2.png)
    In the second operation, pick i=0 and j=1, and merge trees[1] into trees[0].
    Delete trees[1], so trees = [[3,2,5,1,null,4]].
    ![](../java/images/lc_1932_merge_bsts_to_create_single_bst_img3.png)
    The resulting tree, shown above, is a valid BST, so return its root.

**Example 2:**

![](../java/images/lc_1932_merge_bsts_to_create_single_bst_img4.png)
    
    
    **Input:** trees = [[5,3,8],[3,2,6]]
    **Output:** []
    **Explanation:**
    Pick i=0 and j=1 and merge trees[1] into trees[0].
    Delete trees[1], so trees = [[5,3,8,2,6]].
    ![](../java/images/lc_1932_merge_bsts_to_create_single_bst_img5.png)
    The resulting tree is shown above. This is the only valid operation that can be performed, but the resulting tree is not a valid BST, so return null.
    

**Example 3:**

![](../java/images/lc_1932_merge_bsts_to_create_single_bst_img6.png)
    
    
    **Input:** trees = [[5,4],[3]]
    **Output:** []
    **Explanation:** It is impossible to perform any operations.
    

**Constraints:**

  * `n == trees.length`
  * `1 <= n <= 5 * 10^4`
  * The number of nodes in each tree is in the range `[1, 3]`.
  * Each node in the input may have children but no grandchildren.
  * No two roots of `trees` have the same value.
  * All the trees in the input are **valid BSTs**.
  * `1 <= TreeNode.val <= 5 * 10^4`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1932_MergeBstsToCreateSingleBst_Approach1_test.py`](../../../../../../test/python/trees/lc_1932_merge_bsts_to_create_single_bst/Solution1932_MergeBstsToCreateSingleBst_Approach1_test.py) · [`Solution1932_MergeBstsToCreateSingleBst_Approach2_test.py`](../../../../../../test/python/trees/lc_1932_merge_bsts_to_create_single_bst/Solution1932_MergeBstsToCreateSingleBst_Approach2_test.py) · [`Solution1932_MergeBstsToCreateSingleBst_Approach3_test.py`](../../../../../../test/python/trees/lc_1932_merge_bsts_to_create_single_bst/Solution1932_MergeBstsToCreateSingleBst_Approach3_test.py)

### 🐍 Python 1: Merge BSTs to Create Single BST — Tree Merging & BST Validation Optimization. — [`Solution1932_MergeBstsToCreateSingleBst_Approach1.py`](./Solution1932_MergeBstsToCreateSingleBst_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/merge-bsts-to-create-single-bst/solutions/8142768/)_

```python
from collections import defaultdict

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution1932_MergeBstsToCreateSingleBst_Approach1:
    def canMerge(self, trees: list[TreeNode]) -> TreeNode:
        root_map = {tree.val: tree for tree in trees}  # Map each tree root by its value
        leaf_map = defaultdict(int)  # Track leaf nodes and their values
        used_roots = set()  # Track which roots have been merged

        # Fill the leaf_map with the values of the leaf nodes
        for tree in trees:
            if tree.left:
                leaf_map[tree.left.val] += 1
            if tree.right:
                leaf_map[tree.right.val] += 1

        def merge_into_tree(node):
            """ Helper to merge a tree into the current one based on matching leaves and roots. """
            if not node:
                return node
            if node.left and node.left.val in root_map and node.left.val not in used_roots:
                used_roots.add(node.left.val)
                node.left = root_map[node.left.val]
                merge_into_tree(node.left)
            if node.right and node.right.val in root_map and node.right.val not in used_roots:
                used_roots.add(node.right.val)
                node.right = root_map[node.right.val]
                merge_into_tree(node.right)
            return node

        def is_valid_bst(node, min_val, max_val):
            """ Validate the tree to ensure it's still a valid BST. """
            if not node:
                return True
            if not (min_val < node.val < max_val):
                return False
            return (is_valid_bst(node.left, min_val, node.val) and
                    is_valid_bst(node.right, node.val, max_val))

        # Find the root that has no corresponding leaf in any other tree
        root = None
        for tree in trees:
            if leaf_map[tree.val] == 0:  # If this root is not a leaf in any other tree
                if root:
                    return None  # If more than one tree has this condition, return None
                root = tree

        if not root:
            return None  # No valid starting root

        # Perform merging
        merge_into_tree(root)

        # Check if all roots were merged
        if len(used_roots) != len(trees) - 1:
            return None

        # Validate if the final tree is a valid BST
        return root if is_valid_bst(root, float('-inf'), float('inf')) else None
```

### 🐍 Python 2: Python3 | O(n) | Root Identification, DFS Merge & BST Validation — [`Solution1932_MergeBstsToCreateSingleBst_Approach2.py`](./Solution1932_MergeBstsToCreateSingleBst_Approach2.py)

#### 📝 Explanation

**Intuition**

Every sub-tree root must attach to a matching leaf in another tree, meaning the true root of the merged BST will never appear as a leaf anywhere. Once we find that unique starting root, we can greedily attach matching sub-trees via DFS and verify that all trees were used and the final tree is a valid BST.

**Approach**

1. **Find Starting Root:** Collect all leaf values into a `leaves` set. Find the single root whose value is not in `leaves` (return `None` if 0 or >1 exist).
2. **Map Remaining Trees:** Store all other trees in a dictionary `{tree.val: tree}` for $O(1)$ lookup.
3. **Merge via DFS:** Traverse from `start_root`. Whenever a leaf matches a key in `tree_map`, pop it and attach its left and right children, continuing recursion into the newly merged nodes.
4. **Validate:** Ensure `tree_map` is empty (all trees connected) and run a range-based BST check `(low < val < high)`.

**Complexity**

- Time complexity:
$$O(n)$$ — Each tree has at most 3 nodes and is processed/popped once.

- Space complexity:
$$O(n)$$ — For the leaves set, tree_map, and recursion stack.

_Explanation source: [original post](https://leetcode.com/problems/merge-bsts-to-create-single-bst/solutions/8621137/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1932_MergeBstsToCreateSingleBst_Approach2:
    def canMerge(self, trees: List[TreeNode]) -> Optional[TreeNode]:
        leaves = set()
        for tree in trees:
            if tree.left:
                leaves.add(tree.left.val)
            if tree.right:
                leaves.add(tree.right.val)

        start_root = None
        for tree in trees:
            if tree.val not in leaves:
                if start_root is not None:
                    return None
                start_root = tree

        if start_root is None:
            return None

        tree_map = { tree.val : tree for tree in trees if tree.val != start_root.val}

        def merge_tree(root):
            if not root:
                return 

            if not root.left and not root.right and root.val in tree_map:
                matched_tree = tree_map.pop(root.val)
                root.left = matched_tree.left
                root.right = matched_tree.right

            merge_tree(root.left)
            merge_tree(root.right)

        merge_tree(start_root)

        if tree_map:
            return None

        def validate(root , low , high):
            if not root:
                return True

            if not (low < root.val < high):
                return False

            return validate(root.right , root.val , high) and validate(root.left , low , root.val)

        if validate(start_root , float("-inf") , float("inf")):
            return start_root

        return None
```

### 🐍 Python 3: python soln: DFS/BFS to validate roots/graph -> construct and validate BST — [`Solution1932_MergeBstsToCreateSingleBst_Approach3.py`](./Solution1932_MergeBstsToCreateSingleBst_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/merge-bsts-to-create-single-bst/solutions/8350621/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1932_MergeBstsToCreateSingleBst_Approach3:
    def canMerge(self, trees: List[TreeNode]) -> Optional[TreeNode]:
        n = len(trees)
        # 1: Build root_map (root_value → tree_index)
        root_map = {tree.val: i for i, tree in enumerate(trees)}

        # 2: Build leaf_map with parent context
        leaf_map = defaultdict(list)  # val -> [(tree_idx, low_b, high_b, leaf_node, parent_node, is_left), ...]
        for i, tree in enumerate(trees):
            # (node, low_b, high_b, parent_node, is_left_child_flag)
            stack = [(tree, float('-inf'), float('inf'), None, None)]
            while stack:
                node, low_b, high_b, parent, is_left = stack.pop()
                if not node.left and not node.right:  # leaf
                    leaf_map[node.val].append((i, low_b, high_b, node, parent, is_left))
                else:
                    if node.right:
                        stack.append((node.right, node.val, high_b, node, False))
                    if node.left:
                        stack.append((node.left, low_b, node.val, node, True))

        # 3: Build parent array (tree indices only)
        parent = [-1] * n  # -1 = no parent
        for i in range(n):
            r = trees[i].val
            candidates = [entry for entry in leaf_map[r] if entry[0] != i]  # Exclude self
            if len(candidates) == 1:
                parent[i] = candidates[0][0]
            elif len(candidates) > 1:
                return None  # Ambiguous attachment (multiple valid leaves)
            else:
                parent[i] = -1 # candidate root

        # 4: Validate root conditions
        roots = [i for i in range(n) if parent[i] == -1]
        if len(roots) != 1: 
            return None
        candidate = roots[0]

        if n > 1:
            # Check if candidate's value appears as leaf in ANY OTHER tree
            for entry in leaf_map.get(trees[candidate].val, []):
                if entry[0] != candidate:  # entry[0] is tree_idx
                    return None  # Found in another tree → invalid root

        # 5: graph validation: BFS over tree indices to check cycles 
        children = [[] for _ in range(n)]
        for i in range(n):
            if parent[i] != -1:
                children[parent[i]].append(i)

        visited = [False] * n
        q = deque([candidate])
        visited[candidate] = True
        count = 1
        while q:
            u = q.popleft()
            for v in children[u]:
                if visited[v]: 
                    return None  # cycle
                visited[v] = True
                count += 1
                q.append(v)
        if count != n: 
            return None  # disconnected

        # 5. construct merged BST
        # Compute processing order: deepest trees first (bottom-up in attachment graph)
        depth = [-1] * n
        depth[candidate] = 0
        q = deque([candidate])
        while q:
            u = q.popleft()
            for v in children[u]:  # children from validated attachment graph
                depth[v] = depth[u] + 1
                q.append(v)
        order = sorted(range(n), key=lambda i: depth[i], reverse=True)  # deepest first

        # Attach in bottom-up order
        for tree_idx in order:  # deepest trees first
            for child_idx in children[tree_idx]:
                attach_val = trees[child_idx].val
                # Find exact leaf entry in parent tree (tree_idx) for this attachment
                candidates = [e for e in leaf_map[attach_val] if e[0] == tree_idx]
                _, _, _, _, parent_node, is_left = candidates[0]

                # Replace parent's child pointer with CHILD TREE'S ROOT NODE
                if is_left:
                    parent_node.left = trees[child_idx]  # Attach entire child tree HERE
                else:
                    parent_node.right = trees[child_idx]

        # 6. Validate BST properties
        def is_valid_bst(node, low=float('-inf'), high=float('inf')):
            if not node:
                return True
            if not (low < node.val < high):
                return False
            return (is_valid_bst(node.left, low, node.val) and 
                    is_valid_bst(node.right, node.val, high))

        if not is_valid_bst(trees[candidate]):
            return None

        # Return fully merged root if all validation passed
        return trees[candidate]
```
