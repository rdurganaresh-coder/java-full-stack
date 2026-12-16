# Problem: Combinations
# Approach: [Backtracking🔥] | Most Easy to Understand Solution🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/combinations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0077_Combinations_Approach1:
    def combine(self, n: int, k: int) -> List[List[int]]:
        res = []

        def backtrack(start, comb):
            if len(comb) == k:
                res.append(comb[:])
                return
            for i in range(start, n + 1):
                comb.append(i)
                backtrack(i + 1, comb)
                comb.pop()

        backtrack(1, [])
        return res
