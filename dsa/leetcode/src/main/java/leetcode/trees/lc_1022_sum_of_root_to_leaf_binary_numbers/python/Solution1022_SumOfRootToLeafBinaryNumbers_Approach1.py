# Problem: Sum of Root To Leaf Binary Numbers
# Approach: 🔥Naruto Beats 100% | See It In Action | Video🔥
# Source: https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1022_SumOfRootToLeafBinaryNumbers_Approach1:
    def sumRootToLeaf(self, root):

        def dfs(node, current):
            if not node:
                return 0

            # Build binary number
            current = current * 2 + node.val

            # If leaf node
            if not node.left and not node.right:
                return current

            # Return sum of left and right subtree
            return dfs(node.left, current) + dfs(node.right, current)

        return dfs(root, 0)
