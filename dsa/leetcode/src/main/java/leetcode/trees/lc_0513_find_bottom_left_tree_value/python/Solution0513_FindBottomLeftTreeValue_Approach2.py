# Problem: Find Bottom Left Tree Value
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-bottom-left-tree-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0513_FindBottomLeftTreeValue_Approach2:
    def findBottomLeftValue(self, root):
        queue = deque()
        current = root
        queue.append(current)

        while queue:
            current = queue.popleft()

            if current.right:
                queue.append(current.right)

            if current.left:
                queue.append(current.left)

        return current.val
