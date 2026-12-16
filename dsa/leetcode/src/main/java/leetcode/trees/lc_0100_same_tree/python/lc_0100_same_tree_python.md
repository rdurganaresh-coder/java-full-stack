[← Back to Trees & Tries](../../README.md)

# 🧩 #100 — Same Tree (Python)

## 📖 Problem Statement

Given the roots of two binary trees `p` and `q`, write a function to check if they are the same or not.

Two binary trees are considered the same if they are structurally identical, and the nodes have the same value.

**Example 1:**

![](../java/images/lc_0100_same_tree_img1.jpg)
    
    
    **Input:** p = [1,2,3], q = [1,2,3]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0100_same_tree_img2.jpg)
    
    
    **Input:** p = [1,2], q = [1,null,2]
    **Output:** false
    

**Example 3:**

![](../java/images/lc_0100_same_tree_img3.jpg)
    
    
    **Input:** p = [1,2,1], q = [1,1,2]
    **Output:** false
    

**Constraints:**

  * The number of nodes in both trees is in the range `[0, 100]`.
  * `-10^4 <= Node.val <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0100_SameTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0100_same_tree/Solution0100_SameTree_Approach1_test.py) · [`Solution0100_SameTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0100_same_tree/Solution0100_SameTree_Approach2_test.py)

### 🐍 Python 1: 【Video】Find true cases — [`Solution0100_SameTree_Approach1.py`](./Solution0100_SameTree_Approach1.py)

#### 📝 Explanation

**Intuition**

Find true cases.

**Solution Video Link**

**[⭐️ 100. Same Tree video is available from here](https://youtu.be/tRFQ7p0ucUw)**

**You can understand my solution with visualization and I have more +450 including System Design videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

If we find a false case, we should return false, so let's focus on true cases.

I think we have two true cases.

---

⭐️ Points

1. both values at the same place are the same
2. both values at the same place are null

---

I believe the point 1 is easy to understand right? The point 2 is a case where we reach end of tree which is the next node of leaf nodes. In the example below, under `node 2` and `node 3`

If we find true cases, we move to the next node, if not, we should return false immediately.

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
`n` is the total number of nodes in the binary trees.

- Space complexity: $$O(h)$$ or$$ O(n)$$
`h` is height of deeper tree. That is average. In the worst case, $$O(n)$$ because of skewed tree.

**Step by step algorithm**

1. **Check if both trees are empty (both p and q are None):**

This condition checks if both `p` and `q` are `None`, indicating that both trees are empty. If this condition is met, it returns `True`, indicating that the trees are the same.

2. **Check if both trees are non-empty and have the same root value:**

If both `p` and `q` are non-empty and have the same root value, we recursively call the `isSameTree` function on their left and right subtrees. This recursive call checks if the left subtrees of `p` and `q` are the same and if the right subtrees of `p` and `q` are the same. If all these conditions are met, it returns `True`, indicating that the trees are the same.

3. **Return False if none of the above conditions are met:**

If none of the above conditions are met, it means that the trees are not the same, so it returns `False`.

This algorithm efficiently determines if two binary trees are the same by recursively comparing their structures and node values.

---

**Bonus**

Can you modify the solution codes? Here is another way to solve the question.

I changed the first condition.

from

to

If we use `or`, we have to check if both nodes are `null or not`. And if both nodes are `null`, we should return `true`, if not, return `false`.

The reason why we check `null` again is that if `p` is `null`, `not p` is `true`, so we don't know `q` is not null yet.

If we don't meet the first condition above, that means both nodes are not `null`, so just compare both values and go to `left` and `right`.

---

Thank you for reading my post.

⭐️ My previous video

_Explanation source: [original post](https://leetcode.com/problems/same-tree/solutions/6129568/)_

```python
class Solution0100_SameTree_Approach1:
    def isSameTree(self, p: Optional[TreeNode], q: Optional[TreeNode]) -> bool:
        if not p and not q:
            return True

        if p and q and p.val == q.val:
            return self.isSameTree(p.left, q.left) and self.isSameTree(p.right, q.right)

        return False
```

### 🐍 Python 2: NeetCode Python — [`Solution0100_SameTree_Approach2.py`](./Solution0100_SameTree_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class Solution0100_SameTree_Approach2:
    def isSameTree(self, p: Optional[TreeNode], q: Optional[TreeNode]) -> bool:
        if not p and not q:
            return True
        if p and q and p.val == q.val:
            return self.isSameTree(p.left, q.left) and self.isSameTree(p.right, q.right)
        else:
            return False
```
