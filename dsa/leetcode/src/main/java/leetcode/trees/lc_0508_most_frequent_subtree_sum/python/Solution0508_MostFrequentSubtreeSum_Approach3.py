# Problem: Most Frequent Subtree Sum
# Approach: Post-Order Sums in a Hash Map | C++ Java Python JS
# Source: https://leetcode.com/problems/most-frequent-subtree-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import sys

sys.setrecursionlimit(20000)


class Solution0508_MostFrequentSubtreeSum_Approach3:
    def abc(self, x: Dict[int, int], r: Optional[TreeNode]) -> int:
        if r is None:
            return 0
        a = self.abc(x, r.left)
        b = self.abc(x, r.right)
        x[a + b + r.val] = x.get(a + b + r.val, 0) + 1
        return a + b + r.val

    def findFrequentTreeSum(self, root: Optional[TreeNode]) -> List[int]:
        x = {}
        self.abc(x, root)
        mx = 1
        for c in x.values():
            mx = max(mx, c)
        ans = []
        for s, c in x.items():
            if c == mx:
                ans.append(s)
        return ans
