# Problem: Super Ugly Number
# Approach: Python in 10 lines, Dijkstra
# Source: https://leetcode.com/problems/super-ugly-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq as q

class Solution0313_SuperUglyNumber:
    def nthSuperUglyNumber(self, n: int, primes: List[int]) -> int:
        queue, visited, x, i = [1], set(), None, 0
        while i < n:
            x = q.heappop(queue)
            if x in visited:
                continue
            visited.add(x)
            i += 1
            for p in primes:
                q.heappush(queue, x * p)
        return x
