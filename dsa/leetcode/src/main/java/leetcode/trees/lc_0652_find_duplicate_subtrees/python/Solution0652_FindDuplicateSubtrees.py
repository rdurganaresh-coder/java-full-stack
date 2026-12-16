# Problem: Find Duplicate Subtrees
# Approach: 🌲Find Duplicate Subtrees | Postorder DFS, Tree Serialization & HashMap Explained
# Source: https://leetcode.com/problems/find-duplicate-subtrees/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0652_FindDuplicateSubtrees:
    def findDuplicateSubtrees(self, root):
        from collections import defaultdict

        freq = defaultdict(int)
        ans = []

        def helper(node):
            if node is None:
                return "N"

            s = (str(node.val) + "," +
                 helper(node.left) + "," +
                 helper(node.right))

            if freq[s] == 1:
                ans.append(node)

            freq[s] += 1

            return s

        helper(root)
        return ans
