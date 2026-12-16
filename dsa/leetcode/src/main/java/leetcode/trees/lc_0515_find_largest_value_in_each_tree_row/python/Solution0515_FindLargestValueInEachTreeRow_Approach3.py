# Problem: Find Largest Value in Each Tree Row
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/find-largest-value-in-each-tree-row/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0515_FindLargestValueInEachTreeRow_Approach3:
    def largestValues(self, root: Optional[TreeNode]) -> List[int]:
        if not root:
            return []

        ans = []
        stack = [(root, 0)]

        while stack:
            node, depth = stack.pop()
            if depth == len(ans):
                ans.append(node.val)
            else:
                ans[depth] = max(ans[depth], node.val)

            if node.left:
                stack.append((node.left, depth + 1))
            if node.right:
                stack.append((node.right, depth + 1))

        return ans
