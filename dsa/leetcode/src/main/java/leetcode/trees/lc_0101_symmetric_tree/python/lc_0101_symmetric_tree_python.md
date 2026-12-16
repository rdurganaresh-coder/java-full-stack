[← Back to Trees & Tries](../../README.md)

# 🧩 #101 — Symmetric Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, _check whether it is a mirror of itself_ (i.e., symmetric around its center).

**Example 1:**

![](../java/images/lc_0101_symmetric_tree_img1.jpg)
    
    
    **Input:** root = [1,2,2,3,4,4,3]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0101_symmetric_tree_img2.jpg)
    
    
    **Input:** root = [1,2,2,null,3,null,3]
    **Output:** false
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Could you solve it both recursively and iteratively?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0101_SymmetricTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0101_symmetric_tree/Solution0101_SymmetricTree_Approach1_test.py) · [`Solution0101_SymmetricTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0101_symmetric_tree/Solution0101_SymmetricTree_Approach2_test.py) · [`Solution0101_SymmetricTree_Approach3_test.py`](../../../../../../test/python/trees/lc_0101_symmetric_tree/Solution0101_SymmetricTree_Approach3_test.py)

### 🐍 Python 1: 【Video】Going to left side and right side at the same time — [`Solution0101_SymmetricTree_Approach1.py`](./Solution0101_SymmetricTree_Approach1.py)

#### 📝 Explanation

**Intuition**

Going to left side and right side at the same time

---

**Solution Video**

**[⭐️ Symmetric Tree video is available from here](https://youtu.be/ywAZyIjRmoo)**

Thank you for your support!

---

**Approach**

We are going to left side and right side at the same time.

We have two base cases.

---

◽️ Base Cases

If both sides are null at the same time, return `True` because we reach the end of a tree.

If one of sides is null, return `False` because it's not symmetric.

---

**How we move to left side and right side?**

Look at the tree below. This is a `True` case.

Every time we have to compare two nodes from both sides.

---

⭐️ Points

If we go left on the left side, we should go right on the right side.(= node `2` case).

If we go right on the left side, we should go left on the right side.(= node `3` case).

---

**Because `True` case of the tree is like mirror from center line.**

Easy!😄
Let's see solution codes!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(h)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. **Helper Function `is_mirror` Definition**

- **Explanation**: `is_mirror` is a nested helper function that checks if two subtrees (`n1` and `n2`) are mirror images of each other. This function will be called recursively to compare corresponding nodes in the left and right subtrees of the tree.

**2. **Base Case: Both Nodes Are `None`**

- **Explanation**: If both `n1` and `n2` are `None`, it means that both corresponding nodes in the left and right subtrees are absent. Since an empty subtree is symmetric to another empty subtree, this part of the code returns `True`.

**3. **Base Case: One Node Is `None` and the Other Is Not**

- **Explanation**: If one of the nodes (`n1` or `n2`) is `None` while the other is not, it means that the structure of the two subtrees is different, and therefore they cannot be mirror images of each other. This part of the code returns `False`.

**4. **Recursive Case: Compare Values and Subtrees**

- **Explanation**: This line checks three conditions:
  1. The values of `n1` and `n2` should be the same (`n1.val == n2.val`).
  2. The left subtree of `n1` should be a mirror image of the right subtree of `n2` (`is_mirror(n1.left, n2.right)`).
  3. The right subtree of `n1` should be a mirror image of the left subtree of `n2` (`is_mirror(n1.right, n2.left)`).

  If all three conditions are `True`, the function returns `True`, indicating that the subtrees rooted at `n1` and `n2` are mirror images of each other.

**5. **Initial Call to `is_mirror`**

- **Explanation**: The `isSymmetric` method calls the `is_mirror` function with the left and right children of the root node (`root.left` and `root.right`). This initiates the recursive process of checking whether the left and right subtrees of the root are mirror images of each other.

**6. **Return the Result**

- **Explanation**: The final result of the `is_mirror` function call determines whether the tree is symmetric. If the left and right subtrees of the root are mirror images, the function returns `True`; otherwise, it returns `False`.

---

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ 100 Same Tree video is available from here](https://youtu.be/tRFQ7p0ucUw)**

_Explanation source: [original post](https://leetcode.com/problems/symmetric-tree/solutions/6104800/)_

```python
class Solution0101_SymmetricTree_Approach1:
    def isSymmetric(self, root: Optional[TreeNode]) -> bool:

        def is_mirror(n1, n2): # n1:left, n2:right
            if not n1 and not n2:
                return True

            if not n1 or not n2:
                return False

            return n1.val == n2.val and is_mirror(n1.left, n2.right) and is_mirror(n1.right, n2.left)

        return is_mirror(root.left, root.right)
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0101_SymmetricTree_Approach2.py`](./Solution0101_SymmetricTree_Approach2.py)

#### 📝 Explanation

**Key Idea**

A binary tree is symmetric if:
1. Its left and right subtrees have the same structure.
2. The values in the left and right subtrees mirror each other.

---

**Approach**

We can solve this using **recursion** or **iteration**:
1. **Recursive Approach**:
   - Compare the left and right subtrees of the root.
   - For two subtrees to be mirrors:
     - Their root values must be equal.
     - The left subtree of one must be a mirror of the right subtree of the other, and vice versa.
   - Recursively check this condition for all nodes.

2. **Iterative Approach**:
   - Use a queue to perform a level-order traversal, checking symmetry at each level.
   - Push pairs of nodes to the queue for comparison.

---

**Algorithm**

**Recursive**

1. If the root is `null`, the tree is symmetric.
2. Define a helper function that:
   - Compares the values of two nodes.
   - Recursively checks the left subtree of the first node with the right subtree of the second, and vice versa.
3. Return `true` if all checks pass.

**Iterative**

1. Use a queue to store node pairs for comparison.
2. While the queue is not empty:
   - Remove a pair from the queue.
   - Check if both nodes are `null`. If yes, continue.
   - If only one is `null`, return `false`.
   - Check if their values are equal.
   - Add their children to the queue in a mirrored order (left-right for one node and right-left for the other).

---

**Complexity Analysis**

- **Time Complexity**: O(n), where n is the number of nodes in the tree. Each node is visited once.
- **Space Complexity**:
  - Recursive: O(h), where h is the height of the tree (call stack).
  - Iterative: O(n), for the queue in the worst case.

---

**Code Implementation**

**C++**

**Iterative Approach** :

---

**Java**

**Iterative Approach** :

---

**Python 3**

**Iterative Approach**

---

**Example Walkthrough**

**Example 1**

- **Input**: `[1, 2, 2, 3, 4, 4, 3]`
- **Execution**:
  - Compare `2` and `2`: Equal.
  - Compare `3` and `3`: Equal.
  - Compare `4` and `4`: Equal.
- **Output**: `true`.

**Example 2**

- **Input**: `[1, 2, 2, null, 3, null, 3]`
- **Execution**:
  - Compare `2` and `2`: Equal.
  - Compare `null` and `3`: Not equal.
- **Output**: `false`.

---

**Edge Cases**

1. **Empty Tree**: `root = null` → Symmetric (`true`).
2. **Single Node**: `root = [1]` → Symmetric (`true`).
3. **Unbalanced Tree**: `root = [1, 2, 2, 3, null, null, 3]` → Not symmetric (`false`).

_Explanation source: [original post](https://leetcode.com/problems/symmetric-tree/solutions/6090418/)_

```python
class Solution0101_SymmetricTree_Approach2:
    def isSymmetric(self, root: Optional[TreeNode]) -> bool:
        if not root:
            return True
        return self.isMirror(root.left, root.right)

    def isMirror(self, t1: Optional[TreeNode], t2: Optional[TreeNode]) -> bool:
        if not t1 and not t2:
            return True
        if not t1 or not t2:
            return False
        return (t1.val == t2.val and
                self.isMirror(t1.left, t2.right) and
                self.isMirror(t1.right, t2.left))
```

### 🐍 Python 3: NeetCode Python — [`Solution0101_SymmetricTree_Approach3.py`](./Solution0101_SymmetricTree_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0101_SymmetricTree_Approach3:
    def isSymmetric(self, root: Optional[TreeNode]) -> bool:
        if not root.left and not root.right:
            return True
        queueLeft = deque()
        queueRight = deque()

        queueLeft.appendleft(root.left)
        queueRight.appendleft(root.right)

        while queueLeft and queueRight:
            nodeLeft, nodeRight = queueLeft.pop(), queueRight.pop()
            if not nodeLeft and not nodeRight:
                continue
            # both node must exist
            # if exists thet must have the same value
            if not nodeLeft or not nodeRight or nodeLeft.val != nodeRight.val:
                return False

            queueLeft.appendleft(nodeLeft.left)
            queueLeft.appendleft(nodeLeft.right)

            queueRight.appendleft(nodeRight.right)
            queueRight.appendleft(nodeRight.left)
        return not (queueLeft or queueRight)
```
