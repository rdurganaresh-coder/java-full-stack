[← Back to Trees & Tries](../../README.md)

# 🧩 #654 — Maximum Binary Tree (Python)

## 📖 Problem Statement

You are given an integer array `nums` with no duplicates. A **maximum binary tree** can be built recursively from `nums` using the following algorithm:

  1. Create a root node whose value is the maximum value in `nums`.
  2. Recursively build the left subtree on the **subarray prefix** to the **left** of the maximum value.
  3. Recursively build the right subtree on the **subarray suffix** to the **right** of the maximum value.



Return _the**maximum binary tree** built from _`nums`.

**Example 1:**

![](../java/images/lc_0654_maximum_binary_tree_img1.jpg)
    
    
    **Input:** nums = [3,2,1,6,0,5]
    **Output:** [6,3,5,null,2,0,null,null,1]
    **Explanation:** The recursive calls are as follow:
    - The largest value in [3,2,1,6,0,5] is 6. Left prefix is [3,2,1] and right suffix is [0,5].
        - The largest value in [3,2,1] is 3. Left prefix is [] and right suffix is [2,1].
            - Empty array, so no child.
            - The largest value in [2,1] is 2. Left prefix is [] and right suffix is [1].
                - Empty array, so no child.
                - Only one element, so child is a node with value 1.
        - The largest value in [0,5] is 5. Left prefix is [0] and right suffix is [].
            - Only one element, so child is a node with value 0.
            - Empty array, so no child.
    

**Example 2:**

![](../java/images/lc_0654_maximum_binary_tree_img2.jpg)
    
    
    **Input:** nums = [3,2,1]
    **Output:** [3,null,2,null,1]
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 1000`
  * All integers in `nums` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0654_MaximumBinaryTree_test.py`](../../../../../../test/python/trees/lc_0654_maximum_binary_tree/Solution0654_MaximumBinaryTree_test.py)

### 🐍 Python 1: Java || Python || ✅Monotonic Decreasing Stack || Clean code🔥🔥 — [`Solution0654_MaximumBinaryTree.py`](./Solution0654_MaximumBinaryTree.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to build a Maximum Binary Tree such that:

- The root is the maximum element in the array.

- The left subtree is the maximum binary tree of the elements to the left.

- The right subtree is the maximum binary tree of the elements to the right.

The recursive approach works but may degrade to O(n²) if the array is sorted (always searching for the maximum and slicing subarrays).

We can do better by observing that each number in the array:

- Becomes a parent for all the numbers smaller than it to its left (they get popped off the stack).

- Becomes the right child of the nearest greater number to its left (the one that remains in the stack).

This leads to a monotonic decreasing stack solution that constructs the tree in O(n).

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize an empty stack to maintain nodes in decreasing order of values.

2. For each num in nums:

    - Create a new TreeNode current.

    - While the stack is not empty and the top element is smaller than num:

        - Pop nodes and set them as the left child of current.

    - If the stack is not empty after popping:

        - The current top (a larger number) should have current as its right child.

    - Push current onto the stack.

3. At the end, the bottom of the stack holds the root of the tree.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**🥺Please Upvote🥺**

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-tree/solutions/7238071/)_

```python
# Definition for a binary tree node.
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution0654_MaximumBinaryTree:
    def constructMaximumBinaryTree(self, nums):
        stack = []

        for num in nums:
            current = TreeNode(num)

            # Pop smaller elements and make them left child
            while stack and stack[-1].val < num:
                current.left = stack.pop()

            # The last bigger element in stack becomes parent (right child link)
            if stack:
                stack[-1].right = current

            stack.append(current)

        # The root is at the bottom of the stack
        return stack[0]
```
