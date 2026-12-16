[← Back to Trees & Tries](../../README.md)

# 🧩 #236 — Lowest Common Ancestor of a Binary Tree (Python)

## 📖 Problem Statement

Given a binary tree, find the lowest common ancestor (LCA) of two given nodes in the tree.

According to the [definition of LCA on Wikipedia](https://en.wikipedia.org/wiki/Lowest_common_ancestor): “The lowest common ancestor is defined between two nodes `p` and `q` as the lowest node in `T` that has both `p` and `q` as descendants (where we allow **a node to be a descendant of itself**).”

**Example 1:**

![](../java/images/lc_0236_lowest_common_ancestor_of_a_binary_tree_img1.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
    **Output:** 3
    **Explanation:** The LCA of nodes 5 and 1 is 3.
    

**Example 2:**

![](../java/images/lc_0236_lowest_common_ancestor_of_a_binary_tree_img2.png)
    
    
    **Input:** root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
    **Output:** 5
    **Explanation:** The LCA of nodes 5 and 4 is 5, since a node can be a descendant of itself according to the LCA definition.
    

**Example 3:**
    
    
    **Input:** root = [1,2], p = 1, q = 2
    **Output:** 1
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 10^5]`.
  * `-10^9 <= Node.val <= 10^9`
  * All `Node.val` are **unique**.
  * `p != q`
  * `p` and `q` will exist in the tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0236_lowest_common_ancestor_of_a_binary_tree/Solution0236_LowestCommonAncestorOfABinaryTree_Approach1_test.py) · [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0236_lowest_common_ancestor_of_a_binary_tree/Solution0236_LowestCommonAncestorOfABinaryTree_Approach2_test.py) · [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_0236_lowest_common_ancestor_of_a_binary_tree/Solution0236_LowestCommonAncestorOfABinaryTree_Approach3_test.py)

### 🐍 Python 1: 【Video】For everyone who doesn't understand how DFS works. — [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach1.py`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach1.py)

#### 📝 Explanation

**Intuition**

Using DFS.

---

**Solution Video**

**[⭐️ 236. Lowest Common Ancestor of a Binary Tree is available from here](https://youtu.be/qZAAgeZFZh0)**

Thank you for your support!

---

**Approach**

Since the LCA and target nodes are in a vertical path relationship, I think choosing DFS would be a good option.

We move left until node `6`.

node `6` is one of target nodes. We traverse all paths under node 6, so let's go back to left of node `5` with node `6`

We have right path from node `5`. Let's go.

- Why we go back to node `5` with node `4`?

 Because if we already found both target left and right(= `p` and `q`), current node(node `2`) is LCA. But we don't find them yet, so we return node of left or right if we have one of the nodes. In this case, we return node `4` to node `5`.

Now node `5` is lowest node in the tree and we found `p` and `q`. That means current node `5` is LCA for node `6` and node `4`.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
`n` is the number of nodes in the tree.

- Space complexity: $$O(h)$$
`h` is the height of the tree.

---

Thank you for reading my post.

**Similar question**

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/solutions/6750643/)_

```python
class Solution0236_LowestCommonAncestorOfABinaryTree_Approach1:
    def lowestCommonAncestor(self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode') -> 'TreeNode':
        if not root or root == p or root == q:
            return root

        left = self.lowestCommonAncestor(root.left, p, q)
        right = self.lowestCommonAncestor(root.right, p, q)

        if left and right:
            return root

        return left or right
```

### 🐍 Python 2:  [Beats 100% 🔥] | Easiest Explanation and Code🚀| Java, Python, C++, JavaScript — [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach2.py`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach2.py)

#### 📝 Explanation

**💡 Intuition**

The idea is to traverse the tree and find the node where both `p` and `q` split into different subtrees.
That node is the **Lowest Common Ancestor**.
We use postorder traversal to return the LCA once both sides have non-null results.

---

**🛠️ Approach**

- Base case: If `root` is `null`, return `null`.
- If `root` is equal to either `p` or `q`, return `root`.
- Recursively check left and right subtree.
  - If both return non-null, current node is the LCA.
  - If only one is non-null, propagate it upward.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(h)$$ (due to recursion stack)

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/solutions/6911440/)_

```python
class Solution0236_LowestCommonAncestorOfABinaryTree_Approach2:
    def lowestCommonAncestor(self, root, p, q):
        if not root or root == p or root == q:
            return root
        left = self.lowestCommonAncestor(root.left, p, q)
        right = self.lowestCommonAncestor(root.right, p, q)
        if left and right:
            return root
        return left if left else right
```

### 🐍 Python 3: ✅ 🔥 6 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0236_LowestCommonAncestorOfABinaryTree_Approach3.py`](./Solution0236_LowestCommonAncestorOfABinaryTree_Approach3.py)

#### 📝 Explanation

**Approach**

**Core Idea**

Instead of traversing the tree multiple times or maintaining extra data structures like parent pointers or ancestor sets, we directly calculate the LCA during a single DFS traversal.

1. **Key Insight**:
   - If a node has both \( p \) and \( q \) in its left and right subtrees, then it is the LCA.
   - If a node itself is \( p \) or \( q \), it could be the LCA (if the other node is below it in one of its subtrees).

2. **DFS Behavior**:
   - Traverse the tree using DFS.
   - For each node:
     - Check its left and right subtrees recursively.
     - If both subtrees return a non-null value, the current node is the LCA.
     - Otherwise, return the non-null child (it might be the potential LCA).

3. **Early Stopping**:
   - If a node is \( p \) or \( q \), return it immediately without further recursion.

---

**Steps**

1. Start a DFS from the root.
2. For each node:
   - If the current node is \( p \) or \( q \), return it.
   - Recur for the left and right children.
3. If both left and right subtrees return non-null, the current node is the LCA.
4. If only one subtree is non-null, propagate it upwards.

---

**Algorithm**

**Python Code**

---

**C++ Code**

---

**Java Code**

---

**Complexity**

**Time Complexity**

- O(n) : We visit each node exactly once in the DFS.

**Space Complexity**

-  O(h) : Maximum recursion depth, where  h  is the height of the tree.
  -  O(log n)  for a balanced tree.
  -  O(n)  for a skewed tree.

---

**Example Walkthrough**

**Example 1**

Tree:

Input:
- \( p = 5, q = 1 \)

Execution:
1. Start DFS at root (3).
2. Recur for left subtree (5):
   - Node 5 matches \( p \). Return 5.
3. Recur for right subtree (1):
   - Node 1 matches \( q \). Return 1.
4. Both left and right subtrees of 3 return non-null (5 and 1). Return 3.

Output:

---

_Explanation source: [original post](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/solutions/6132488/)_

```python
class Solution0236_LowestCommonAncestorOfABinaryTree_Approach3:
    def lowestCommonAncestor(self, root: TreeNode, p: TreeNode, q: TreeNode) -> TreeNode:
        def dfs(node):
            # Base case: null node
            if not node:
                return None

            # If the current node is either p or q, return it
            if node == p or node == q:
                return node

            # Recur for left and right children
            left = dfs(node.left)
            right = dfs(node.right)

            # If both left and right return a non-null value, current node is LCA
            if left and right:
                return node

            # Otherwise, return the non-null child (or null if both are null)
            return left if left else right

        # Start the DFS from the root
        return dfs(root)
```
