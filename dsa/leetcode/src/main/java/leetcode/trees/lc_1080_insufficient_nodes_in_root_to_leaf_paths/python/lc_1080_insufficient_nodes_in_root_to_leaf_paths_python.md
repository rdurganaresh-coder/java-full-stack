[← Back to Trees & Tries](../../README.md)

# 🧩 #1080 — Insufficient Nodes in Root to Leaf Paths (Python)

## 📖 Problem Statement

Given the `root` of a binary tree and an integer `limit`, delete all **insufficient nodes** in the tree simultaneously, and return _the root of the resulting binary tree_.

A node is **insufficient** if every root to **leaf** path intersecting this node has a sum strictly less than `limit`.

A **leaf** is a node with no children.

**Example 1:**

![](../java/images/lc_1080_insufficient_nodes_in_root_to_leaf_paths_img1.png)
    
    
    **Input:** root = [1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14], limit = 1
    **Output:** [1,2,3,4,null,null,7,8,9,null,14]
    

**Example 2:**

![](../java/images/lc_1080_insufficient_nodes_in_root_to_leaf_paths_img2.png)
    
    
    **Input:** root = [5,4,8,11,null,17,4,7,1,null,null,5,3], limit = 22
    **Output:** [5,4,8,11,null,17,4,7,null,null,null,5]
    

**Example 3:**

![](../java/images/lc_1080_insufficient_nodes_in_root_to_leaf_paths_img3.png)
    
    
    **Input:** root = [1,2,-3,-5,null,4,null], limit = -1
    **Output:** [1,null,-3,4]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 5000]`.
  * `-10^5 <= Node.val <= 10^5`
  * `-10^9 <= limit <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1080_InsufficientNodesInRootToLeafPaths_Approach1_test.py`](../../../../../../test/python/trees/lc_1080_insufficient_nodes_in_root_to_leaf_paths/Solution1080_InsufficientNodesInRootToLeafPaths_Approach1_test.py) · [`Solution1080_InsufficientNodesInRootToLeafPaths_Approach2_test.py`](../../../../../../test/python/trees/lc_1080_insufficient_nodes_in_root_to_leaf_paths/Solution1080_InsufficientNodesInRootToLeafPaths_Approach2_test.py)

### 🐍 Python 1:  How to Prune a Binary Tree Like a Pro — [`Solution1080_InsufficientNodesInRootToLeafPaths_Approach1.py`](./Solution1080_InsufficientNodesInRootToLeafPaths_Approach1.py)

#### 📝 Explanation

**Intuition**

We want to delete every node that **does not lie on any root-to-leaf path whose sum ≥ limit**.

This is the classic pattern where you ask:

> “If I go down this subtree, is there at least one valid path that survives?”

This screams **post-order DFS**:
process children → decide if this node is valid → return whether it should be kept.

Each recursive call should return a boolean:
**does this subtree contain ANY sufficient root-to-leaf path?**

If not, remove that child.

If both children are insufficient, this node is also insufficient *unless it is itself a leaf and meets the sum requirement*.

---

**Approach**

**DFS(node, current_sum)**

1. If node is `None`:
   → return `False` (no valid path here)

2. Add node.val to current_sum.

3. If node is a **leaf**:
   - If `current_sum >= limit`: keep it → return `True`
   - Else prune it → return `False`

4. Recurse left and right:

5. If a child is not good, set it to `None`.

6. Return `left_good or right_good` because at least one valid path must exist through this node.

Finally:
- If the root returns False → return None (delete whole tree)
- Else return root

**ASCII Example**

Suppose the tree is:

And the limit = 3.

We evaluate **bottom-up**.

---

**Step 1 — Evaluate leaves**

Leaves are: `4`, `-5`, `6`

Paths:

- Path 1 → 2 → 4   → sum = **7**  ≥ 3 → KEEP
- Path 1 → 2 → -5  → sum = **-2** < 3 → REMOVE
- Path 1 → -3 → 6  → sum = **4** ≥ 3 → KEEP

Marking results:

---

**Step 2 — Process node `2`**

Node `2` has:

- left child survives (4)
- right child deleted (-5)

At least one valid path remains → node 2 stays.

---

**Step 3 — Process node `-3`**

Node `-3` has:

- right child survives (6)

Thus node `-3` also stays.

---

**Step 4 — Process root `1`**

Root has at least one surviving path on both sides:

Valid paths:

So the entire tree survives.

---

**Final pruned tree (ASCII)**

---

---

**Complexity**

- **Time:** O(n) — single DFS through the tree
- **Space:** O(h) recursion stack (h = height of tree)

---

_Explanation source: [original post](https://leetcode.com/problems/insufficient-nodes-in-root-to-leaf-paths/solutions/7692738/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1080_InsufficientNodesInRootToLeafPaths_Approach1:
    def sufficientSubset(self, root: Optional[TreeNode], limit: int) -> Optional[TreeNode]:

        def dfs(node,path_sum):
            if not node:
                return False

            curr = path_sum + node.val

            if not node.left and not node.right:
                return curr >= limit

            left_good = dfs(node.left,curr)
            right_good = dfs(node.right,curr)

            if not left_good:
                node.left = None
            if not right_good:
                node.right = None

            return left_good or right_good

        return root if dfs(root,0) else None
```

### 🐍 Python 2: Simple Python 3 Solution | Explained ✅ — [`Solution1080_InsufficientNodesInRootToLeafPaths_Approach2.py`](./Solution1080_InsufficientNodesInRootToLeafPaths_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Basically just brute force and check every path that intersects every such node. But obviously too slow.
**Approach**

<!-- Describe your approach to solving the problem. -->
Use recursion to go to each root-to-leaf path. Guaranteed to reach a leaf. Keep track of a `sum` variable in the recursion function. Use this to check with `limit`. Keep track of the sums of the paths to every leaf. Check those sums with `limit` and mark the paths with sum < `limit`. Remove those {sum < `limit`} paths. While there are still marked paths, repeat.

**Complexity**

- Time complexity: Close to $$O(K * N)$$ but more like $$O(N)$$
K = amount of iterations the "there are still marked paths?" loop
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/insufficient-nodes-in-root-to-leaf-paths/solutions/6431968/)_

```python
# Definition for a binary tree node.
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right
class Solution1080_InsufficientNodesInRootToLeafPaths_Approach2:
    def insufficient(self, root, sum):
        if not root: return None
        if not root.left and not root.right:
            self.results.append(sum >= self.limit)
            if sum < self.limit: return None
            return root
        if root.left: root.left = self.insufficient(root.left, sum + root.left.val)
        if root.right: root.right = self.insufficient(root.right, sum + root.right.val)
        if not root.left and not root.right: return None
        return root

    def sufficientSubset(self, root, limit: int):
        if not root: return None
        self.limit = limit
        self.results = []
        root = self.insufficient(root, root.val)
        while False in self.results:
            self.results = []
            if not root: return None
            root = self.insufficient(root, root.val)
        return root
```
