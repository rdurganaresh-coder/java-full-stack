[← Back to Trees & Tries](../../README.md)

# 🧩 #865 — Smallest Subtree with all the Deepest Nodes (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, the depth of each node is **the shortest distance to the root**.

Return _the smallest subtree_ such that it contains **all the deepest nodes** in the original tree.

A node is called **the deepest** if it has the largest depth possible among any node in the entire tree.

The **subtree** of a node is a tree consisting of that node, plus the set of all descendants of that node.

**Example 1:**

![](../java/images/lc_0865_smallest_subtree_with_all_the_deepest_nodes_img1.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4]
    **Output:** [2,7,4]
    **Explanation:** We return the node with value 2, colored in yellow in the diagram.
    The nodes coloured in blue are the deepest nodes of the tree.
    Notice that nodes 5, 3 and 2 contain the deepest nodes in the tree but node 2 is the smallest subtree among them, so we return it.
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [1]
    **Explanation:** The root is the deepest node in the tree.
    

**Example 3:**
    
    
    **Input:** root = [0,1,3,null,2]
    **Output:** [2]
    **Explanation:** The deepest node in the tree is 2, the valid subtrees are the subtrees of nodes 2, 1 and 0 but the subtree of node 2 is the smallest.
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[1, 500]`.
  * `0 <= Node.val <= 500`
  * The values of the nodes in the tree are **unique**.



**Note:** This question is the same as 1123: <https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/>

---

## 🐍 Python Solutions

**Python tests:** [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1_test.py`](../../../../../../test/python/trees/lc_0865_smallest_subtree_with_all_the_deepest_nodes/Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1_test.py) · [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2_test.py`](../../../../../../test/python/trees/lc_0865_smallest_subtree_with_all_the_deepest_nodes/Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2_test.py) · [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3_test.py`](../../../../../../test/python/trees/lc_0865_smallest_subtree_with_all_the_deepest_nodes/Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1.py`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1.py)

```python
class Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach1(object):
    def subtreeWithAllDeepest(self, root):
        # Tag each node with it's depth.
        depth = {None: -1}
        def dfs(node, parent = None):
            if node:
                depth[node] = depth[parent] + 1
                dfs(node.left, node)
                dfs(node.right, node)
        dfs(root)

        max_depth = max(depth.itervalues())

        def answer(node):
            # Return the answer for the subtree at node.
            if not node or depth.get(node, None) == max_depth:
                return node
            L, R = answer(node.left), answer(node.right)
            return node if L and R else L or R

        return answer(root)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2.py`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2.py)

```python
class Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach2(object):
    def subtreeWithAllDeepest(self, root):
        # The result of a subtree is:
        # Result.node: the largest depth node that is equal to or
        #              an ancestor of all the deepest nodes of this subtree.
        # Result.dist: the number of nodes in the path from the root
        #              of this subtree, to the deepest node in this subtree.
        Result = collections.namedtuple("Result", ("node", "dist"))
        def dfs(node):
            # Return the result of the subtree at this node.
            if not node: return Result(None, 0)
            L, R = dfs(node.left), dfs(node.right)
            if L.dist > R.dist: return Result(L.node, L.dist + 1)
            if L.dist < R.dist: return Result(R.node, R.dist + 1)
            return Result(node, L.dist + 1)

        return dfs(root).node
```

### 🐍 Python 3: Simple Count Of deepest — [`Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3.py`](./Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3.py)

#### 📝 Explanation

**LeetCode 865 — Smallest Subtree with All the Deepest Nodes**

---

**🧠 Intuition**

Think of the binary tree as a **hierarchy** starting from a root (top) and going downward through children.

- The **depth** of a node is how far it is from the root.
- The **deepest nodes** are those that are **farthest away from the root** (maximum depth).
- There may be:
  - **One deepest node** → that node alone forms the answer.
  - **Multiple deepest nodes** → we need the **smallest subtree** that contains *all* of them.

What does *smallest subtree* really mean?

> It means the **lowest (deepest) node** in the tree such that **all deepest nodes lie inside its subtree**.

This is exactly the definition of the **Lowest Common Ancestor (LCA)** of all deepest nodes.

So the real problem becomes:

> **Find the LCA of all nodes at maximum depth.**

---

**🔍 Key Observations**

1. **All deepest nodes lie on the same level**.
2. If we know:
   - who the deepest nodes are
   - who each node’s parent is
   then we can move upward until all deepest nodes converge at a single node.

3. That meeting point is the root of the **smallest subtree containing all deepest nodes**.

---

**🛠️ Strategy Overview**

We solve this in **two clean phases**:

---

**Phase 1: Find All Deepest Nodes (BFS)**

**Why BFS?**

- Breadth-First Search naturally traverses the tree **level by level**.
- The **last level visited** in BFS contains *all deepest nodes*.

**What we track during BFS**

- A **queue** to traverse level by level.
- A **parent map** to remember each node’s parent (needed later).
- A list that always stores the **current level’s nodes**.
  - After BFS finishes, this list will contain **only deepest nodes**.

**Result of Phase 1**

- A list of all deepest nodes.
- A mapping from every node → its parent.

---

**Phase 2: Move Up Until All Nodes Meet (LCA Logic)**

Now we have multiple deepest nodes. What next?

**Idea**

- Put all deepest nodes into a **set**.
- While the set contains more than one node:
  - Replace every node in the set with its **parent**.
- Eventually, all paths will **merge into a single node**.

Why does this work?

- All nodes move upward **one level at a time**.
- The first point where *all paths intersect* is their **Lowest Common Ancestor**.
- That node is the **smallest subtree root** that contains all deepest nodes.

---

**✅ Final Outcome**

- If there is only one deepest node → return it.
- If there are many → return their **LCA**, found by upward merging.

---

**🧮 Complexity Analysis**

**⏱ Time Complexity: **O(N)**

- **BFS Traversal**: Visits each node once → `O(N)`
- **Upward merging**:
  - In the worst case (a skewed tree), nodes move up `O(H)` times
  - Since `H ≤ N`, total time is still linear

➡️ **Overall: `O(N)`**

---

**📦 Space Complexity: **O(N)**

- **Parent Map**: Stores parent for every node → `O(N)`
- **Queue (BFS)**: Can store up to one full level → `O(N)`
- **Set of deepest nodes**: At most one level → `O(N)`

➡️ **Overall: `O(N)`**

---

_Explanation source: [original post](https://leetcode.com/problems/smallest-subtree-with-all-the-deepest-nodes/solutions/7479342/)_

```python
from collections import deque

class Solution0865_SmallestSubtreeWithAllTheDeepestNodes_Approach3:
    def subtreeWithAllDeepest(self, root):
        if not root:
            return None

        parent = {root: None}
        q = deque([root])

        last_level = []

        # BFS traversal
        while q:
            size = len(q)
            last_level = []
            for _ in range(size):
                node = q.popleft()
                last_level.append(node)

                if node.left:
                    parent[node.left] = node
                    q.append(node.left)
                if node.right:
                    parent[node.right] = node
                    q.append(node.right)

        # last_level contains all deepest nodes
        deepest = set(last_level)

        # Move up until they meet
        while len(deepest) > 1:
            deepest = {parent[node] for node in deepest}

        return deepest.pop()
```
