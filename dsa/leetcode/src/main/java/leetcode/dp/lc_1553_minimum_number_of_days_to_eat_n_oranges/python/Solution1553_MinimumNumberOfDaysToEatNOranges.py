# Problem: Minimum Number of Days to Eat N Oranges
# Approach: Minimum Number of Days to Eat N Oranges — DP & Greedy Reduction Optimization.
# Source: https://leetcode.com/problems/minimum-number-of-days-to-eat-n-oranges/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1553_MinimumNumberOfDaysToEatNOranges:
    def minDays(self, n: int) -> int:
        ans = 0
        queue = [n]
        seen = set()
        while queue: #bfs 
            newq = []
            for x in queue: 
                if x == 0: return ans 
                seen.add(x)
                if x-1 not in seen: newq.append(x-1)
                if x % 2 == 0 and x//2 not in seen: newq.append(x//2)
                if x % 3 == 0 and x//3 not in seen: newq.append(x//3)
            ans += 1
            queue = newq
