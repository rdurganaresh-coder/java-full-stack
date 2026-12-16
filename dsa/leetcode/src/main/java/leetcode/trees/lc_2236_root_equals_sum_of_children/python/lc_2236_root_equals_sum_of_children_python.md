[← Back to Trees & Tries](../../README.md)

# 🧩 #2236 — Root Equals Sum of Children (Python)

## 📖 Problem Statement

You are given the `root` of a **binary tree** that consists of exactly `3` nodes: the root, its left child, and its right child.

Return `true` _if the value of the root is equal to the**sum** of the values of its two children, or _`false` _otherwise_.

**Example 1:**

![](../java/images/lc_2236_root_equals_sum_of_children_img1.png)
    
    
    **Input:** root = [10,4,6]
    **Output:** true
    **Explanation:** The values of the root, its left child, and its right child are 10, 4, and 6, respectively.
    10 is equal to 4 + 6, so we return true.
    

**Example 2:**

![](../java/images/lc_2236_root_equals_sum_of_children_img2.png)
    
    
    **Input:** root = [5,3,1]
    **Output:** false
    **Explanation:** The values of the root, its left child, and its right child are 5, 3, and 1, respectively.
    5 is not equal to 3 + 1, so we return false.
    

**Constraints:**

  * The tree consists only of the root, its left child, and its right child.
  * `-100 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2236_RootEqualsSumOfChildren_Approach1_test.py`](../../../../../../test/python/trees/lc_2236_root_equals_sum_of_children/Solution2236_RootEqualsSumOfChildren_Approach1_test.py) · [`Solution2236_RootEqualsSumOfChildren_Approach2_test.py`](../../../../../../test/python/trees/lc_2236_root_equals_sum_of_children/Solution2236_RootEqualsSumOfChildren_Approach2_test.py) · [`Solution2236_RootEqualsSumOfChildren_Approach3_test.py`](../../../../../../test/python/trees/lc_2236_root_equals_sum_of_children/Solution2236_RootEqualsSumOfChildren_Approach3_test.py)

### 🐍 Python 1: Easiest One Liner Solution In All Languages!!! Must Check Out!!! — [`Solution2236_RootEqualsSumOfChildren_Approach1.py`](./Solution2236_RootEqualsSumOfChildren_Approach1.py)

#### 📝 Explanation

**Intuition**

- The problem requires us to check whether the value of the root node is equal to the sum of its two child nodes. Since the tree has only three nodes (**root, left child, and right child**), we can directly compare these values **without recursion** or **complex traversal**.

**Approach**

1. Access the value of the root node.
1. Access the values of the left and right child nodes.
1. Compare the root's value with the sum of its left and right child node values.
1. Return true if they are equal, otherwise false.

**Complexity**

- Time complexity: $$O(1)$$
  No traversal is needed; only direct comparisons of the three nodes.

- Space complexity: $$O(1)$$
No extra data structures are used.

_Explanation source: [original post](https://leetcode.com/problems/root-equals-sum-of-children/solutions/6295151/)_

```python
class Solution2236_RootEqualsSumOfChildren_Approach1:
    def checkTree(self, root):
        return root.val == root.left.val + root.right.val
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2236_RootEqualsSumOfChildren_Approach2.py`](./Solution2236_RootEqualsSumOfChildren_Approach2.py)

#### 📝 Explanation

**Intuition**

Looking at this problem, I need to verify if the root node's value equals the sum of its two children's values. Since the tree only has three nodes (root and two children), this is a straightforward comparison - just check if root.val equals left child's value plus right child's value.

**Approach**

I'm using direct value comparison:
1. Extract the root node's value
2. Extract the left child's value
3. Extract the right child's value
4. Return whether root value equals the sum of left and right values
5. Use a single return statement with the comparison

This is a simple one-level tree check with no recursion needed since we only care about the root and its immediate children.

**Complexity**

- Time complexity: $$O(1)$$
  We only access three nodes and perform one addition and one comparison, all constant-time operations.

- Space complexity: $$O(1)$$
  We only store three integer values regardless of input, using constant space.

_Explanation source: [original post](https://leetcode.com/problems/root-equals-sum-of-children/solutions/7454880/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution2236_RootEqualsSumOfChildren_Approach2:
    def checkTree(self, root):
        root_val = root.val
        left_val = root.left.val
        right_val = root.right.val

        return root_val == (right_val + left_val)
```

### 🐍 Python 3: Simple one liner solution with explanation(Python3). — [`Solution2236_RootEqualsSumOfChildren_Approach3.py`](./Solution2236_RootEqualsSumOfChildren_Approach3.py)

#### 📝 Explanation

**This is my very first solution post. Please give me an upvote; it would really motivate me to continue. I hope you like the solution.👍**

**Intuition**

**The problem is simple: we are given a binary tree with a root and two children. We need to check whether the value of the root node is equal to the sum of its left and right child nodes. Since the tree has only three nodes (root, left, right), we can directly access them without recursion.**

**Approach**

**We access the val attribute of the left and right child nodes and add them together. Then, we compare this sum to the val of the root node. If they are equal, we return True; otherwise, we return False.**

**Complexity**

- Time complexity: $$O(1)$$
We perform a constant number of operations regardless of input    size.

- Space complexity: $$O(1)$$
No additional space is used beyond a few variables.

**Happy coding 👏👏**

_Explanation source: [original post](https://leetcode.com/problems/root-equals-sum-of-children/solutions/7263057/)_

```python
# Definition for a binary tree node.

class Solution2236_RootEqualsSumOfChildren_Approach3:
    def checkTree(self, root: Optional[TreeNode]) -> bool:
        return root.left.val + root.right.val == root.val
```
