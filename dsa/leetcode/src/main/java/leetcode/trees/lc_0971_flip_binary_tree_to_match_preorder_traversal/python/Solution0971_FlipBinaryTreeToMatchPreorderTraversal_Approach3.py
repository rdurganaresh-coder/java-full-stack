# Problem: Flip Binary Tree To Match Preorder Traversal
# Approach: Intuitive Simple Solution || Iterative Pre-order
# Source: https://leetcode.com/problems/flip-binary-tree-to-match-preorder-traversal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach3:
    def flipMatchVoyage(self, root, voyage):
        swaps = []
        i = 0
        stack = [root]
        while stack:
            q = stack.pop()

            if not q.val == voyage[i]:
                return [-1]

            if q.left is None and q.right is None:
                pass
            elif q.left is None:
                if not q.right.val == voyage[i+1]:
                    return [-1]
            elif q.right is None:
                if not q.left.val == voyage[i+1]:
                    return [-1]
            else:
                if not q.left.val == voyage[i+1]:
                    q.left, q.right = q.right, q.left
                    swaps.append(q.val)

            if q.right:
                stack.append(q.right)
            if q.left:
                stack.append(q.left)

            i += 1
        return swaps
