# Problem: Lowest Common Ancestor of Deepest Leaves
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach1:
    def lcaDeepestLeaves(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        def dfs(root):
            if not root:
                return 0, None

            left = dfs(root.left)
            right = dfs(root.right)

            if left[0] > right[0]:
                return left[0] + 1, left[1]
            if left[0] < right[0]:
                return right[0] + 1, right[1]
            return left[0] + 1, root

        return dfs(root)[1]
