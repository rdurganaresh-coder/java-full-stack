[← Back to Trees & Tries](../../README.md)

# 🧩 #559 — Maximum Depth of N-ary Tree (Python)

## 📖 Problem Statement

Given a n-ary tree, find its maximum depth.

The maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.

_Nary-Tree input serialization is represented in their level order traversal, each group of children is separated by the null value (See examples)._

**Example 1:**

![](../java/images/lc_0559_maximum_depth_of_n_ary_tree_img1.png)
    
    
    **Input:** root = [1,null,3,2,4,null,5,6]
    **Output:** 3
    

**Example 2:**

![](../java/images/lc_0559_maximum_depth_of_n_ary_tree_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
    **Output:** 5
    

**Constraints:**

  * The total number of nodes is in the range `[0, 10^4]`.
  * The depth of the n-ary tree is less than or equal to `1000`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0559_MaximumDepthOfNAryTree_test.py`](../../../../../../test/python/trees/lc_0559_maximum_depth_of_n_ary_tree/Solution0559_MaximumDepthOfNAryTree_test.py)

### 🐍 Python 1: 💢☠💫Easiest👾Faster✅💯 Lesser🧠 🎯 C++✅Python3🐍✅Java✅C✅Python🐍✅C#✅ — [`Solution0559_MaximumDepthOfNAryTree.py`](./Solution0559_MaximumDepthOfNAryTree.py)

#### 📝 Explanation

**Intuition**

***The Idea is Quite Simple, we need to find the maximum depth of n-ary tree. So we can break down this into some cases***
1. Let's suppose root itself is null. In that case no root, no depth. so simply return 0.
2. Second case will be if we have root but it's children's are null. In that case we need to return 1 because we only have root, so that itself is the maximum depth.
3. Otherwise we have a tree, in that case suppose we are at a node, so every node contribute 1 in that depth.
4. So if we are at any node, let's ensure to account that in depth and immediately move to it's child so that we can ensure to  move till every depth.
5. Finally answer contains our maximum answer.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
      O(N)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
      O(N)

_Explanation source: [original post](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/solutions/5659919/)_

```python
#Python3 Code
"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children
"""

class Solution0559_MaximumDepthOfNAryTree:
    def maxDepth(self, root: 'Node') -> int:
        if not root:
            return 0
        if len(root.children) == 0:
            return 1
        n = -1
        for node in root.children:
            n = max(n, self.maxDepth(node) + 1)
        return n
```
