[← Back to Trees & Tries](../../README.md)

# 🧩 #144 — Binary Tree Preorder Traversal (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _the preorder traversal of its nodes' values_.

**Example 1:**

**Input:** root = [1,null,2,3]

**Output:** [1,2,3]

**Explanation:**

![](../java/images/lc_0144_binary_tree_preorder_traversal_img1.png)

**Example 2:**

**Input:** root = [1,2,3,4,5,null,8,null,null,6,7,9]

**Output:** [1,2,4,5,6,7,3,8,9]

**Explanation:**

![](../java/images/lc_0144_binary_tree_preorder_traversal_img2.png)

**Example 3:**

**Input:** root = []

**Output:** []

**Example 4:**

**Input:** root = [1]

**Output:** [1]

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0144_BinaryTreePreorderTraversal_Approach1_test.py`](../../../../../../test/python/trees/lc_0144_binary_tree_preorder_traversal/Solution0144_BinaryTreePreorderTraversal_Approach1_test.py) · [`Solution0144_BinaryTreePreorderTraversal_Approach2_test.py`](../../../../../../test/python/trees/lc_0144_binary_tree_preorder_traversal/Solution0144_BinaryTreePreorderTraversal_Approach2_test.py) · [`Solution0144_BinaryTreePreorderTraversal_Approach3_test.py`](../../../../../../test/python/trees/lc_0144_binary_tree_preorder_traversal/Solution0144_BinaryTreePreorderTraversal_Approach3_test.py)

### 🐍 Python 1: 【Video】Recursive Solution and Stack Solution — [`Solution0144_BinaryTreePreorderTraversal_Approach1.py`](./Solution0144_BinaryTreePreorderTraversal_Approach1.py)

#### 📝 Explanation

**Intuition**

We should know how to implement inorder, preorder and postorder.

**Solution Video**

■ Timeline
`0:09` Explain Recursive Solution
`1:02` Coding for Recursive Solution
`2:08` Time Complexity and Space Complexity for Recursive Solution
`2:27` Explain Stack Solution
`7:27` Coding for Stack Solution
`8:46` Time Complexity and Space Complexity for Stack Solution

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Solution 1 - Recursive Solution**

To be honest, we should know how to implement inorder, preorder and postorder.

Let's focus on `result.append(root.val)`

---

⭐️ Points

For `Inorder`, we do something `between` left and right.
For `Preorder`, we do something `before` left and right.
For `Postorder`, we do something `after` left and right.

---

We use preorder this time, so do something before left and right.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(h)$$

**Step by Step Algorithm**

**1. **Initialization of the Result List**

   - **Explanation:** An empty list `res` is created to store the values of the nodes as they are visited in preorder (root, left, right) traversal order.

**2. **Definition of the Preorder Function**

   - **Explanation:** A helper function `preorder` is defined, which takes a `node` as its argument. This function will be used to perform the preorder traversal recursively.

**3. **Base Case: Check for Null Node**

   - **Explanation:** This checks if the current `node` is `None` (i.e., if there is no node to process). If the `node` is `None`, the function returns immediately, effectively ending the recursion for that branch of the tree.

**4. **Process the Current Node**

   - **Explanation:** If the current `node` is not `None`, its value is added to the `res` list. This corresponds to visiting the root node in preorder traversal.

**5. **Recursive Call to Traverse the Left Subtree**

   - **Explanation:** The `preorder` function is called recursively on the left child of the current `node`. This moves the traversal to the left subtree, continuing the preorder pattern.

**6. **Recursive Call to Traverse the Right Subtree**

   - **Explanation:** After the left subtree has been fully traversed, the `preorder` function is called recursively on the right child of the current `node`. This ensures that the right subtree is visited after the left subtree, completing the preorder traversal for this node.

**7. **Initiating the Preorder Traversal**

   - **Explanation:** The `preorder` function is initially called with the `root` node of the binary tree. This starts the recursive traversal process from the root of the tree.

**8. **Returning the Result List**

   - **Explanation:** After the entire tree has been traversed, the `res` list, now containing all the node values in preorder order, is returned as the output of the `preorderTraversal` function.

---

**Solution 2 - Stack solution**

I explain stack solution with visualization in the video above.

**Step by Step Algorithm**

**1. **Initialization of the Result List**

   - **Explanation:** An empty list `res` is created to store the values of the nodes as they are visited in preorder (root, left, right) traversal order.

**2. **Check if the Root is Null**

   - **Explanation:** This checks if the `root` node is `None` (i.e., the tree is empty). If the `root` is `None`, the function immediately returns the empty `res` list since there's nothing to traverse.

**3. **Initialization of the Stack**

   - **Explanation:** A stack `st` is initialized with the `root` node as its only element. The stack will be used to manage the traversal process, simulating the recursive call stack in an iterative manner.

**4. **Start of the While Loop**

   - **Explanation:** This `while` loop continues to run as long as there are nodes in the stack (`st`). It ensures that the entire tree is traversed.

**5. **Pop the Top Node from the Stack**

   - **Explanation:** The top node is popped from the stack, meaning it's removed from the stack and assigned to the variable `node`. This is the node that will be processed next.

**6. **Process the Current Node**

   - **Explanation:** The value of the current `node` is added to the `res` list. This corresponds to visiting the root node in the preorder traversal.

**7. **Push the Right Child onto the Stack**

   - **Explanation:** If the current `node` has a right child, that right child is pushed onto the stack. This ensures that after the left subtree is processed, the traversal will move to the right subtree.

**8. **Push the Left Child onto the Stack**

   - **Explanation:** If the current `node` has a left child, that left child is pushed onto the stack. The left child is pushed after the right child so that it will be processed first (since the stack follows the Last-In-First-Out (LIFO) principle), ensuring the preorder sequence (root, left, right) is maintained.

**9. **End of the While Loop**

   - **Explanation:** The loop continues to run, processing each node in the stack in the order they were added, until the stack is empty. This ensures that all nodes are visited in the correct preorder sequence.

**10. **Return the Result List**

   - **Explanation:** After the entire tree has been traversed and all node values have been added to `res`, the `res` list is returned as the final output of the `preorderTraversal` function.

---

Thank you for reading my post.

**Related video.**

Binary Tree Inorder Traversal - LeetCode #94

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-preorder-traversal/solutions/6750158/)_

```python
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

result = []

def inorder(root):
    if not root:
        return []

    inorder(root.left)
    result.append(root.val)
    inorder(root.right)
    return result

def preorder(root):
    if not root:
        return []

    result.append(root.val)
    preorder(root.left)
    preorder(root.right)
    return result

def postorder(root):
    if not root:
        return []

    postorder(root.left)
    postorder(root.right)
    result.append(root.val)
    return result
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0144_BinaryTreePreorderTraversal_Approach2.py`](./Solution0144_BinaryTreePreorderTraversal_Approach2.py)

#### 📝 Explanation

**I prefer Iterative Approach**

**Intuition**

Preorder traversal of a binary tree visits nodes in the following order:
1. **Root** node.
2. **Left subtree**.
3. **Right subtree**.

This traversal is useful when you need to create a prefix notation or evaluate expressions stored in trees.

---

**Approach 1: Recursive Solution**

A straightforward way to implement preorder traversal is by using recursion.

---

**Algorithm**

1. Start with the root node.
2. Visit the root.
3. Recursively traverse the left subtree.
4. Recursively traverse the right subtree.

---

**Steps in Code (Python, C++, Java)**

**Python - Recursive Approach**

---

**C++ - Recursive Approach**

---

**Java - Recursive Approach**

---

**Approach 2: Iterative Solution Using Stack**

To avoid recursion, we can use a stack to mimic the function call stack.

---

**Algorithm**

1. Initialize a stack with the root node.
2. While the stack is not empty:
   - Pop the node and visit it.
   - Push its right child (if any).
   - Push its left child (if any).
3. Return the result.

---

**Python - Iterative Approach**

---

**C++ - Iterative Approach**

---

**Java - Iterative Approach**

---

**Time Complexity**

- **DFS (Recursive and Iterative)**: O(n), where n is the number of nodes in the tree. Each node is visited once.

**Space Complexity**

- **Recursive DFS**: O(h), where h is the height of the tree (due to the call stack).
- **Iterative DFS**: O(h), where h is the height of the tree (due to the stack).

**Example Walkthrough**

For the input `root = [1, null, 2, 3]`, the traversal proceeds as:
1. Visit `1`
2. Move to the right, visit `2`
3. Move to the left, visit `3`

Output: `[1, 2, 3]`.

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-preorder-traversal/solutions/6110646/)_

```python
class Solution0144_BinaryTreePreorderTraversal_Approach2:
    def preorderTraversal(self, root: TreeNode) -> list[int]:
        result = []

        def dfs(node):
            if not node:
                return
            result.append(node.val)  # Visit root
            dfs(node.left)           # Traverse left subtree
            dfs(node.right)          # Traverse right subtree

        dfs(root)
        return result
```

### 🐍 Python 3: 🔥Easiest Way | Beginner Friendly | Dry Run with Diagrams | Beats 100% — [`Solution0144_BinaryTreePreorderTraversal_Approach3.py`](./Solution0144_BinaryTreePreorderTraversal_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The core idea of a preorder traversal is to visit the nodes of a binary tree in a specific, consistent order: Root, then Left subtree, and finally, Right subtree. This means we process a node's value before moving on to its children. This approach is a type of Depth-First Search (DFS), where we explore as far as possible down one branch before backtracking.

**Approach**

<!-- Describe your approach to solving the problem. -->
The most straightforward way to implement this is using a recursive function. We'll create a helper function that performs the traversal.

1. Base Case: The recursive function first checks if the current node is null. If it is, we've reached the end of a branch and simply return.

2. Visit Root: If the node is not null, we "visit" it. For this problem, visiting means adding its value to our result vector. This happens before any recursive calls.

3. Traverse Left: We then make a recursive call on the node's left child. This ensures that the entire left subtree is traversed completely before we move on.

4. Traverse Right: Finally, we make a recursive call on the node's right child, completing the traversal of the current node's subtrees.

This process naturally adheres to the "Root -> Left -> Right" order, building the preorder list as the recursion unfolds.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
We visit each node in the tree exactly once. The time taken is directly proportional to the number of nodes, denoted as n.

- Space complexity: $$O(h)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
The space required is determined by the maximum depth of the recursion call stack. In the worst-case scenario (a completely skewed tree), the recursion depth can be equal to the number of nodes, leading to O(n) space. However, for a balanced tree, the height is (log n), making the space complexity more efficient. Therefore, the space complexity is proportional to the height (h) of the tree.

**Dry Run**

Let's see this approach through a dry run:

**Please Upvote Me**

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-preorder-traversal/solutions/7204776/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
from typing import Optional, List

class Solution0144_BinaryTreePreorderTraversal_Approach3:
    def preorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        result = []

        def preorder_helper(node):
            if not node:
                return
            result.append(node.val)
            preorder_helper(node.left)
            preorder_helper(node.right)

        preorder_helper(root)
        return result
```
