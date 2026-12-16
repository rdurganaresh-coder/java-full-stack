[← Back to Trees & Tries](../../README.md)

# 🧩 #968 — Binary Tree Cameras (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree. We install cameras on the tree nodes where each camera at a node can monitor its parent, itself, and its immediate children.

Return _the minimum number of cameras needed to monitor all nodes of the tree_.

**Example 1:**

![](../java/images/lc_0968_binary_tree_cameras_img1.png)
    
    
    **Input:** root = [0,0,null,0,0]
    **Output:** 1
    **Explanation:** One camera is enough to monitor all nodes if placed as shown.
    

**Example 2:**

![](../java/images/lc_0968_binary_tree_cameras_img2.png)
    
    
    **Input:** root = [0,0,null,0,null,0,null,null,0]
    **Output:** 2
    **Explanation:** At least two cameras are needed to monitor all nodes of the tree. The above image shows one of the valid configurations of camera placement.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `Node.val == 0`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0968_BinaryTreeCameras_Approach1_test.py`](../../../../../../test/python/trees/lc_0968_binary_tree_cameras/Solution0968_BinaryTreeCameras_Approach1_test.py) · [`Solution0968_BinaryTreeCameras_Approach2_test.py`](../../../../../../test/python/trees/lc_0968_binary_tree_cameras/Solution0968_BinaryTreeCameras_Approach2_test.py) · [`Solution0968_BinaryTreeCameras_Approach3_test.py`](../../../../../../test/python/trees/lc_0968_binary_tree_cameras/Solution0968_BinaryTreeCameras_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0968_BinaryTreeCameras_Approach1.py`](./Solution0968_BinaryTreeCameras_Approach1.py)

```python
class Solution0968_BinaryTreeCameras_Approach1(object):
    def minCameraCover(self, root):
        def solve(node):
            # 0: Strict ST; All nodes below this are covered, but not this one
            # 1: Normal ST; All nodes below and incl this are covered - no camera
            # 2: Placed camera; All nodes below this are covered, plus camera here

            if not node: return 0, 0, float('inf')
            L = solve(node.left)
            R = solve(node.right)

            dp0 = L[1] + R[1]
            dp1 = min(L[2] + min(R[1:]), R[2] + min(L[1:]))
            dp2 = 1 + min(L) + min(R)

            return dp0, dp1, dp2

        return min(solve(root)[1:])
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0968_BinaryTreeCameras_Approach2.py`](./Solution0968_BinaryTreeCameras_Approach2.py)

```python
class Solution0968_BinaryTreeCameras_Approach2(object):
    def minCameraCover(self, root):
        self.ans = 0
        covered = {None}

        def dfs(node, par = None):
            if node:
                dfs(node.left, node)
                dfs(node.right, node)

                if (par is None and node not in covered or
                        node.left not in covered or node.right not in covered):
                    self.ans += 1
                    covered.update({node, par, node.left, node.right})

        dfs(root)
        return self.ans
```

### 🐍 Python 3: [Python] Making a Hard Problem Easy! Postorder Traversal with Explanation — [`Solution0968_BinaryTreeCameras_Approach3.py`](./Solution0968_BinaryTreeCameras_Approach3.py)

#### 📝 Explanation

**Introduction**

Given a binary tree, we want to place some cameras on some of the nodes in the tree such that all nodes in the tree are monitored by at least one camera.

**Intuition**

Consider the following binary tree. Where would you place cameras such that the least number of cameras are used to monitor the tree?

The answer is obvious: the root node. Placing the camera on either leaf node will result in us not being able to monitor the other leaf node, and since the root (parent) node is adjacent (in a binary tree sense) to both leaf nodes, putting a camera there covers all three nodes.

Ok, time for a more difficult tree. Where would you place cameras in this tree?

Ok, maybe that wasn't so difficult after all. It's easy to prove that placing cameras on nodes B and C (i.e., 2 cameras used in total) can monitor the whole tree. Notice however that if we started from the root node and worked our way down, it would be difficult (and get increasingly difficult for more complex trees) to predict whether or not a camera is needed; if we tried placing a camera on A, we'd end up requiring 5 cameras.

The trick here is to **use a bottom-up approach equivalent to a postorder traversal**. This becomes apparent if we consider that **each leaf node has only one of two ways it can be monitored**:

1. Place a camera on the leaf node.
2. Place a camera on the parent node of the leaf node.

Since there are more leaf nodes than there are parents, it is safe to assume that placing cameras on parent nodes would be the best strategy. With the added bonus of its parent node being monitored too, we can then **check to see which remaining unmonitored nodes are in a similar situation; i.e., requiring a camera to be placed on itself or on its parent**. We can then treat these nodes as 'new' leaf nodes and repeat the process.

One final question: how do we keep track of which nodes have been monitored? The answer lies in the way the question has been designed: all nodes have been set to $0$. Which means, **we can use different values to assign meaning to the nodes**. We can define a priority list as follows:

- Find unmonitored child nodes (which are left as $0$s) -> the current (parent) node has to have a camera.
- Find child nodes with cameras -> the current (parent) node is monitored.
- Otherwise, the current node is unmonitored, treat as leaf node.

From this priority list, I define **$0$ as unmonitored, $1$ as monitored (camera), and $2$ as monitored (no camera)**. As I traverse up the binary tree, I can easily obtain the identity of the current node by **obtaining the minimum of the two child nodes** (accounting for leaf nodes as edge cases) and deciding from there based on the list above.

**Implementation**

**TC: $O(n)$**, where $n$ is the number of nodes in the binary tree; the postorder traversal visits each node once.
**SC: $O(h)$**, where $h$ is the maximum height of the binary tree, used by implicit function stack via recursion.

---

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-cameras/solutions/2160386/)_

```python
class Solution0968_BinaryTreeCameras_Approach3:
    def minCameraCover(self, root: TreeNode) -> int:
        # set the value of camera nodes to 1
        # set the value of monitored parent nodes to 2
        def dfs(node: Optional[TreeNode]) -> int:
            if not node:
                return 0
            res = dfs(node.left) + dfs(node.right)
            # find out if current node is a root node / next node in line to be monitored
            curr = min(
                node.left.val if node.left else float('inf'),
                node.right.val if node.right else float('inf'),
            )
            if curr == 0:
                # at least one child node requires monitoring, this node must have a camera
                node.val = 1
                res += 1
            elif curr == 1:
                # at least one child node is a camera, this node is already monitored
                node.val = 2
            # if curr == float('inf'), the current node is a leaf node; let the parent node monitor this node
            # if curr == 2, all child nodes are being monitored; treat the current node as a leaf node
            return res
        # ensure that root node is monitored, otherwise, add a camera onto root node
        return dfs(root) + (root.val == 0)
```
