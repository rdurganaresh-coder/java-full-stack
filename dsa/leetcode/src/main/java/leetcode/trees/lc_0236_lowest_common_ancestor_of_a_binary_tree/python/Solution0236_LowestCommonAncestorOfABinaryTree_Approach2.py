# Problem: Lowest Common Ancestor of a Binary Tree
# Approach:  [Beats 100% 🔥] | Easiest Explanation and Code🚀| Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0236_LowestCommonAncestorOfABinaryTree_Approach2:
    def lowestCommonAncestor(self, root, p, q):
        if not root or root == p or root == q:
            return root
        left = self.lowestCommonAncestor(root.left, p, q)
        right = self.lowestCommonAncestor(root.right, p, q)
        if left and right:
            return root
        return left if left else right
