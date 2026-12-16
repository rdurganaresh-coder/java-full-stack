[← Back to Trees & Tries](../../README.md)

# 🧩 #110 — Balanced Binary Tree (Python)

## 📖 Problem Statement

Given a binary tree, determine if it is **height-balanced**.

**Example 1:**

![](../java/images/lc_0110_balanced_binary_tree_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0110_balanced_binary_tree_img2.jpg)
    
    
    **Input:** root = [1,2,2,3,3,null,null,4,4]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** root = []
    **Output:** true
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 5000]`.
  * `-10^4 <= Node.val <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0110_BalancedBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0110_balanced_binary_tree/Solution0110_BalancedBinaryTree_Approach1_test.py) · [`Solution0110_BalancedBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0110_balanced_binary_tree/Solution0110_BalancedBinaryTree_Approach2_test.py) · [`Solution0110_BalancedBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_0110_balanced_binary_tree/Solution0110_BalancedBinaryTree_Approach3_test.py)

### 🐍 Python 1: Bottom-Up DFS - Sentinel Value Approach O(N) | Beats 100% [Multi kanguage] — [`Solution0110_BalancedBinaryTree_Approach1.py`](./Solution0110_BalancedBinaryTree_Approach1.py)

#### 📝 Explanation

**Table of Contents**

[toc]

**Intuition**

The problem asks us to determine if a binary tree is height-balanced. A tree is balanced if the height difference between the left and right subtrees of **every** node is at most 1.

A naive approach would be to calculate the height of the left and right subtrees for every node from the top down. However, calculating height takes $O(N)$, and doing it for every node results in an inefficient $O(N^2)$ time complexity.

We can optimize this by using a **Bottom-Up DFS** approach. Instead of just returning the height, our DFS function can return a special **sentinel value** (like `-1`) if it detects that a subtree is unbalanced. This allows us to validate the tree in a single pass.

**Approach**

We implement a helper function `dfs(node)` that returns the height of the tree rooted at `node`, or `-1` if it is unbalanced.

1.  **Base Case:** If `node` is `null`, return `0` (height of an empty tree).
2.  **Recursive Step (Left):** Recursively call `dfs` on the left child.
    * **Optimization:** If it returns `-1`, it means the left subtree is already unbalanced. We immediately return `-1` (pruning) without checking the right side.
3.  **Recursive Step (Right):** Recursively call `dfs` on the right child.
    * If it returns `-1`, return `-1`.
4.  **Check Balance:** If the absolute difference between the left and right height is greater than `1`, return `-1`.
5.  **Return Height:** If balanced, return the actual height: `1 + max(left_height, right_height)`.

Finally, in the main function, we simply check if `dfs(root)` is not `-1`.

**Complexity**

- **Time complexity:** $$O(N)$$
  We traverse every node exactly once. The "early exit" optimization helps skip unnecessary calculations.

- **Space complexity:** $$O(H)$$
  Where $H$ is the height of the tree (recursion stack). In the worst case (skewed tree), it is $O(N)$; in a balanced tree, it is $O(\log N)$.

_Explanation source: [original post](https://leetcode.com/problems/balanced-binary-tree/solutions/7561741/)_

```python
#py3
class Solution0110_BalancedBinaryTree_Approach1:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:
        def dfs(node):
            if not node:
                return 0

            left = dfs(node.left)
            if left == -1: return -1

            right = dfs(node.right)
            if right == -1: return -1

            if abs(left - right) > 1:
                return -1

            return 1 + max(left, right)

        return dfs(root) != -1
```

### 🐍 Python 2: 【Video】3 points to solve this question — [`Solution0110_BalancedBinaryTree_Approach2.py`](./Solution0110_BalancedBinaryTree_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

---

**Solution Video**

**[⭐️ 110. Balanced Binary Tree video is available from here](https://youtu.be/65AwU6qquPk)**

Thank you for your support!

---

**Approach**

First of all, what is the points to solve this question?

---

 - How do you handle null?
 - How do you calculate height difference?
 - What do you keep for the next recursive process?
---

**How do you handle null?**

Simply, we consider null as balanced. `null` is nothing at current position and both side. **That means the fact that nothing exists makes the left and right sides balanced.**

**How do you calculate height difference?**

The description says "A height-balanced binary tree is a binary tree in which the depth of the two subtrees of every node never differs by more than one."

Since we need to know the height difference, we have to subtract the left and right heights.

For example,

In this case, difference is `1`. But one problem here is that if we calculate

We will get `1`, but these is a case where left height is `4` and right height is `5`. **left height is not always higher than right height.** In that case,

Difference should be `1` for both cases. You could handle this with an if statement, but it might not be the most elegant solution. There’s probably a simpler and smarter way—any ideas?

My answer is to use absolute values, so that we can handle `1` and `-1` as `1`.

**What do you keep for the next recursive process?**

I think we need to pass two pieces of data to the next recursive call. Any ideas?

One is a boolean value to track whether the tree has remained balanced from the leaf nodes up to this point, since every part of the tree must be balanced.

The other is the height of the current subtree, including the current node, which is needed to check if the left and right sides are balanced at this level.

Using these two in the next recursive call should allow us to determine whether the tree is balanced.

---

**Other tree Question**

**[⭐️ Symmetric Tree video is available from here](https://youtu.be/ywAZyIjRmoo)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
In the worst case (a skewed tree), the recursion depth is $$O(n)$$.

**Other tree Question**

**[⭐️ Search in a Binary Search Tree video is available from here](https://youtu.be/kPcYYCbUUEA)**

_Explanation source: [original post](https://leetcode.com/problems/balanced-binary-tree/solutions/8509812/)_

```python
class Solution0110_BalancedBinaryTree_Approach2:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:

        def dfs(root):
            if not root:
                return [True, 0]

            left_balanced, left_height = dfs(root.left)
            right_balanced, right_height = dfs(root.right)

            is_balanced = left_balanced and right_balanced and abs(left_height - right_height) <= 1

            return [is_balanced, 1 + max(left_height, right_height)]

        return dfs(root)[0]
```

### 🐍 Python 3: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0110_BalancedBinaryTree_Approach3.py`](./Solution0110_BalancedBinaryTree_Approach3.py)

#### 📝 Explanation

**Intuition**

A **height-balanced binary tree** is defined as a binary tree where the difference in height between the left and right subtrees of any node is at most 1. The height of a tree is the number of edges on the longest path from the root to any leaf node.

To determine if a binary tree is height-balanced, we need to check two conditions for every node:
1. The left subtree and right subtree must be balanced.
2. The height difference between the left and right subtrees should not exceed 1.

If both conditions hold true for all nodes, then the tree is height-balanced.

**Approach**

- **Height Calculation**: For each node, compute the height of its left and right subtrees. If the difference between the two heights is greater than 1, then the tree is not balanced.
- **Recursive Strategy**: We can use recursion to calculate the height of each subtree while simultaneously checking if the tree is balanced. This avoids redundant calculations.

**Algorithm Steps**

1. **Base Case**: If the current node is `null`, return a height of `0`.
2. **Left and Right Subtree Check**: Recursively check the left and right subtrees. For each node:
   - If either the left or right subtree is unbalanced, return an "unbalanced" state (for example, `-1`).
   - Otherwise, compute the height of the current node by taking the maximum height of its left and right subtrees and adding 1.
3. **Height Difference**: At each node, if the absolute difference between the left and right subtree heights is greater than 1, return `-1` to indicate an unbalanced tree.
4. **Final Check**: If the tree is balanced, return `true`; otherwise, return `false`.

**Time and Space Complexity**

- **Time Complexity**: O(n), where n is the number of nodes in the binary tree. We visit each node exactly once to calculate its height.
- **Space Complexity**: O(h), where h is the height of the tree, due to recursion stack. In the worst case, the space complexity can be O(n), if the tree is skewed.

---

**Code Implementations** : (Comments are added for easy to understand  )**

**C++ Solution**

---

**Java Solution**

---

**Python Solution**

---

**Example Walkthrough**

**Example 1**

- **Input**:
    - `root = [3, 9, 20, null, null, 15, 7]`
- **Process**:
    - The tree is balanced because for every node, the left and right subtrees have a height difference of no more than 1.
- **Output**: `true`

**Example 2**

- **Input**:
    - `root = [1, 2, 2, 3, 3, null, null, 4, 4]`
- **Process**:
    - At node `2`, the left and right subtrees have a height difference of 2, so the tree is unbalanced.
- **Output**: `false`

**Example 3**

- **Input**:
    - `root = []`
- **Process**:
    - An empty tree is trivially balanced.
- **Output**: `true`

---

_Explanation source: [original post](https://leetcode.com/problems/balanced-binary-tree/solutions/6108795/)_

```python
class Solution0110_BalancedBinaryTree_Approach3:
    def isBalanced(self, root: TreeNode) -> bool:
        return self.height(root) != -1

    def height(self, node: TreeNode) -> int:
        if not node:
            return 0  # Base case: empty tree has height 0

        # Recursively get the height of the left subtree
        leftHeight = self.height(node.left)
        if leftHeight == -1:
            return -1  # If the left subtree is unbalanced, return -1

        # Recursively get the height of the right subtree
        rightHeight = self.height(node.right)
        if rightHeight == -1:
            return -1  # If the right subtree is unbalanced, return -1

        # If the height difference between left and right subtrees is more than 1, return -1
        if abs(leftHeight - rightHeight) > 1:
            return -1

        # Return the height of the current node
        return max(leftHeight, rightHeight) + 1
```
