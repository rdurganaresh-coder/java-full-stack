# Problem: Smallest Substring With Identical Characters II
# Approach: Using Greedy + Heap (no binary search) O(n + k * log(n)) Solution
# Source: https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq
class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach3:
    def minLength(self, s: str, numOps: int) -> int:
        one = sum(int(c) != (i % 2) for i, c in enumerate(s))
        if min(one, len(s) - one) <= numOps:
            return 1
        arr = [(n := -len(list(g)), -n, 1) for _, g in groupby(s)]
        heapq.heapify(arr)
        for _ in range(numOps):
            a, b, ops = heapq.heappop(arr)
            heapq.heappush(arr, (-(b // (ops + 1)), b, ops + 1))
        return max(2, -heapq.heappop(arr)[0])
