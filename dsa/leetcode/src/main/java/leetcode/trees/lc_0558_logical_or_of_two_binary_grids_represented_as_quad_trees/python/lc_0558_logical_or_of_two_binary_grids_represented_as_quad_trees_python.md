[← Back to Trees & Tries](../../README.md)

# 🧩 #558 — Logical OR of Two Binary Grids Represented as Quad-Trees (Python)

## 📖 Problem Statement

A Binary Matrix is a matrix in which all the elements are either **0** or **1**.

Given `quadTree1` and `quadTree2`. `quadTree1` represents a `n * n` binary matrix and `quadTree2` represents another `n * n` binary matrix.

Return _a Quad-Tree_ representing the `n * n` binary matrix which is the result of **logical bitwise OR** of the two binary matrixes represented by `quadTree1` and `quadTree2`.

Notice that you can assign the value of a node to **True** or **False** when `isLeaf` is **False** , and both are **accepted** in the answer.

A Quad-Tree is a tree data structure in which each internal node has exactly four children. Besides, each node has two attributes:

  * `val`: True if the node represents a grid of 1's or False if the node represents a grid of 0's.
  * `isLeaf`: True if the node is leaf node on the tree or False if the node has the four children.


    
    
    class Node {
        public boolean val;
        public boolean isLeaf;
        public Node topLeft;
        public Node topRight;
        public Node bottomLeft;
        public Node bottomRight;
    }

We can construct a Quad-Tree from a two-dimensional area using the following steps:

  1. If the current grid has the same value (i.e all `1's` or all `0's`) set `isLeaf` True and set `val` to the value of the grid and set the four children to Null and stop.
  2. If the current grid has different values, set `isLeaf` to False and set `val` to any value and divide the current grid into four sub-grids as shown in the photo.
  3. Recurse for each of the children with the proper sub-grid.

![](../java/images/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees_img1.png)

If you want to know more about the Quad-Tree, you can refer to the [wiki](https://en.wikipedia.org/wiki/Quadtree).

**Quad-Tree format:**

The input/output represents the serialized format of a Quad-Tree using level order traversal, where `null` signifies a path terminator where no node exists below.

It is very similar to the serialization of the binary tree. The only difference is that the node is represented as a list `[isLeaf, val]`.

If the value of `isLeaf` or `val` is True we represent it as **1** in the list `[isLeaf, val]` and if the value of `isLeaf` or `val` is False we represent it as **0**.

**Example 1:**

![](../java/images/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees_img2.png) ![](../java/images/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees_img3.png)
    
    
    **Input:** quadTree1 = [[0,1],[1,1],[1,1],[1,0],[1,0]]
    , quadTree2 = [[0,1],[1,1],[0,1],[1,1],[1,0],null,null,null,null,[1,0],[1,0],[1,1],[1,1]]
    **Output:** [[0,0],[1,1],[1,1],[1,1],[1,0]]
    **Explanation:** quadTree1 and quadTree2 are shown above. You can see the binary matrix which is represented by each Quad-Tree.
    If we apply logical bitwise OR on the two binary matrices we get the binary matrix below which is represented by the result Quad-Tree.
    Notice that the binary matrices shown are only for illustration, you don't have to construct the binary matrix to get the result tree.
    ![](../java/images/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees_img4.png)
    

**Example 2:**
    
    
    **Input:** quadTree1 = [[1,0]], quadTree2 = [[1,0]]
    **Output:** [[1,0]]
    **Explanation:** Each tree represents a binary matrix of size 1*1. Each matrix contains only zero.
    The resulting matrix is of size 1*1 with also zero.
    

**Constraints:**

  * `quadTree1` and `quadTree2` are both **valid** Quad-Trees each representing a `n * n` grid.
  * `n == 2^x` where `0 <= x <= 9`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1_test.py`](../../../../../../test/python/trees/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees/Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1_test.py) · [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2_test.py`](../../../../../../test/python/trees/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees/Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2_test.py) · [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3_test.py`](../../../../../../test/python/trees/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees/Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3_test.py)

### 🐍 Python 1: Logical OR of Two Binary Grids Represented as Quad-Trees-Recursive Quad-Tree Merge. — [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1.py`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/logical-or-of-two-binary-grids-represented-as-quad-trees/solutions/8101721/)_

```python
class Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1:
    def intersect(self, quadTree1: 'Node', quadTree2: 'Node') -> 'Node':
        # If either of the trees is a leaf node, return the appropriate tree
        if quadTree1.isLeaf:
            return quadTree1 if quadTree1.val else quadTree2
        if quadTree2.isLeaf:
            return quadTree2 if quadTree2.val else quadTree1

        # Recursively check the intersection of each child node
        tl = self.intersect(quadTree1.topLeft, quadTree2.topLeft)
        tr = self.intersect(quadTree1.topRight, quadTree2.topRight)
        bl = self.intersect(quadTree1.bottomLeft, quadTree2.bottomLeft)
        br = self.intersect(quadTree1.bottomRight, quadTree2.bottomRight)

        # If all four child nodes are leaves with the same value, return a new leaf node
        if tl.isLeaf and tr.isLeaf and bl.isLeaf and br.isLeaf and tl.val == tr.val == bl.val == br.val:
            return Node(tl.val, True, None, None, None, None)

        # Otherwise, return a new internal node with the four child nodes as children
        return Node(None, False, tl, tr, bl, br)
```

### 🐍 Python 2: 558. Logical OR of Two Binary Grids Represented as Quad-Trees — [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2.py`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

We are asked to compute the **logical OR** of two binary grids represented as **Quad-Trees**, without reconstructing the underlying matrices.

The key observation is that the OR operation allows **early termination**:

* `1 OR anything = 1`
* `0 OR x = x`

This lets us short-circuit large subtrees and avoid unnecessary recursion.

---

**🌳 Recursive Strategy**

We recursively combine the two Quad-Trees using the following rules:

**1. Short-circuit on `True` leaf**

If **either node is a leaf with value `True`**, the result for the entire region must be `True`.

So we immediately return a `True` leaf node.

---

**2. Both nodes are leaves**

If both nodes are leaves, the result is simply the logical OR of their values.

---

**3. Both nodes are internal**

If neither node is a leaf:

* Recursively compute the OR of the four corresponding children
* After recursion, check whether all four children are leaves **with the same value**

  * If so, compress them into a single leaf
  * Otherwise, return an internal node with those four children

This preserves the Quad-Tree’s compressed structure.

---

**4. One leaf, one internal node**

If one node is a leaf:

* If it were `True`, it would have been handled by rule #1
* Otherwise (`False`), OR has no effect

So we can safely return the non-leaf subtree directly.

---

**✅ Correctness Argument**

We prove correctness by **structural recursion** on the Quad-Tree nodes.

**Base Cases**

* If either node is a `True` leaf, the OR of the entire region is `True`, and the algorithm correctly returns a `True` leaf.
* If both nodes are leaves, returning their logical OR is correct by definition.

**Recursive Case**

* When both nodes are internal, the OR operation is applied independently to each quadrant.
* By the inductive hypothesis, the recursive calls produce correct results for each subregion.
* If all four results are identical leaves, collapsing them preserves correctness and minimal representation.

**Leaf vs Internal Case**

* A `False` leaf does not affect the OR result, so returning the other subtree is equivalent to computing the OR pointwise.

Thus, the algorithm correctly computes the logical OR for all valid Quad-Trees.

---
**💻 Code**

---

**⏱️ Complexity Analysis**

* **Time Complexity:** `O(N)`
  Each node is visited at most once.

* **Space Complexity:** `O(H)`
  Recursion depth, where `H` is the height of the Quad-Tree (worst case `O(log n)`).

---

**🏁 Final Notes**

* No matrix reconstruction is required
* Early short-circuiting provides significant optimization
* Tree compression is preserved whenever possible
* Fully compliant with the problem’s Quad-Tree constraints

---

✔️ This solution is **efficient**, **clean**, and **idiomatic** for Quad-Tree problems.

_Explanation source: [original post](https://leetcode.com/problems/logical-or-of-two-binary-grids-represented-as-quad-trees/solutions/7455344/)_

```python
"""
# Definition for a QuadTree node.
class Node:
    def __init__(self, val, isLeaf, topLeft, topRight, bottomLeft, bottomRight):
        self.val = val
        self.isLeaf = isLeaf
        self.topLeft = topLeft
        self.topRight = topRight
        self.bottomLeft = bottomLeft
        self.bottomRight = bottomRight
"""

class Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2:
    def intersect(self, quadTree1: 'Node', quadTree2: 'Node') -> 'Node':
        if (quadTree1.isLeaf and quadTree1.val) or (quadTree2.isLeaf and quadTree2.val):
            return Node(val=True, isLeaf=True, topLeft=None, topRight=None, bottomLeft=None, bottomRight=None)
        elif quadTree1.isLeaf and quadTree2.isLeaf:
            return Node(val=(quadTree1.val or quadTree2.val), isLeaf=True, topLeft=None, topRight=None, bottomLeft=None, bottomRight=None)
        elif not quadTree1.isLeaf and not quadTree2.isLeaf:
            topLeft = self.intersect(quadTree1.topLeft, quadTree2.topLeft)
            topRight = self.intersect(quadTree1.topRight, quadTree2.topRight)
            bottomLeft = self.intersect(quadTree1.bottomLeft, quadTree2.bottomLeft)
            bottomRight = self.intersect(quadTree1.bottomRight, quadTree2.bottomRight)
            leafCount = int(topLeft.isLeaf) + int(topRight.isLeaf) + int(bottomLeft.isLeaf) + int(bottomRight.isLeaf)
            if leafCount == 4:
                value = int(topLeft.val) + int(topRight.val) + int(bottomLeft.val) + int(bottomRight.val)
                if value == 0 or value == 4:
                    return Node(val=bool(value), isLeaf=True, topLeft=None, topRight=None, bottomLeft=None, bottomRight=None)

            return Node(val=None, isLeaf=False, topLeft=topLeft, topRight=topRight, bottomLeft=bottomLeft, bottomRight=bottomRight)
        elif quadTree1.isLeaf:
            return quadTree2
        else:
            return quadTree1
```

### 🐍 Python 3: Recursive Merge Solution — [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3.py`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(N^2)$$, where $$N$$ is side length of the matrix
- Space complexity: $$O(logN)$$

_Explanation source: [original post](https://leetcode.com/problems/logical-or-of-two-binary-grids-represented-as-quad-trees/solutions/7191335/)_

```python
class Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3:
    def intersect(self, quadTree1: 'Node', quadTree2: 'Node') -> 'Node':
        def is_one_leaf(node):
            return (node.topLeft.val == node.topRight.val == node.bottomLeft.val == node.bottomRight.val) and \
                node.topLeft.isLeaf and \
                node.topRight.isLeaf and \
                node.bottomLeft.isLeaf and \
                node.bottomRight.isLeaf

        def merge(qt1, qt2):
            # if either one is leaf and val == 1, return leaf node with 1
            if (qt1.isLeaf and qt1.val == 1) or (qt2.isLeaf and qt2.val == 1):
                return Node(val=1, isLeaf=True)
            # if both are leaf and val == 0, return leaf node with 0
            if (qt1.isLeaf and qt1.val == 0) and (qt2.isLeaf and qt2.val == 0):
                return Node(val=0, isLeaf=True)

            # merge two trees otherwise
            root = Node(val=1, isLeaf=False)
            root.topLeft = merge(qt1.topLeft if qt1.topLeft else qt1, qt2.topLeft if qt2.topLeft else qt2)
            root.topRight = merge(qt1.topRight if qt1.topRight else qt1, qt2.topRight if qt2.topRight else qt2)
            root.bottomLeft = merge(qt1.bottomLeft if qt1.bottomLeft else qt1, qt2.bottomLeft if qt2.bottomLeft else qt2)
            root.bottomRight = merge(qt1.bottomRight if qt1.bottomRight else qt1, qt2.bottomRight if qt2.bottomRight else qt2)

            # if all children are leaf and have same val, return a single big leaf
            if is_one_leaf(root):
                return Node(val=root.topLeft.val, isLeaf=True)
            return root

        return merge(quadTree1, quadTree2)
```
