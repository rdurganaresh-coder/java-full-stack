# Problem: Lowest Common Ancestor of a Binary Search Tree
# Approach: 【Video】All you have to do is just to understand Binary Search Tree
# Source: https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0235_LowestCommonAncestorOfABinarySearchTree_Approach1:
    def lowestCommonAncestor(self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode') -> 'TreeNode':

        while root:
            if p.val > root.val and q.val > root.val:
                root = root.right
            elif p.val < root.val and q.val < root.val:
                root = root.left
            else:
                return root
