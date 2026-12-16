# Problem: Lowest Common Ancestor of Deepest Leaves
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
# Source: https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1123_LowestCommonAncestorOfDeepestLeaves_Approach3:
    def lcaDeepestLeaves(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        def helper(node):
            if not node:
                return (0, None)
            l_depth, l_lca = helper(node.left)
            r_depth, r_lca = helper(node.right)
            if l_depth == r_depth:
                return (l_depth + 1, node)
            elif l_depth > r_depth:
                return (l_depth + 1, l_lca)
            else:
                return (r_depth + 1, r_lca)

        return helper(root)[1]
