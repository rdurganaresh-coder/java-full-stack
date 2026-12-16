# Problem: Intervals Between Identical Elements
# Approach: [ Kotlin | Java | C++ | Python ] Simple Hash Map solution, detailed explanation, beats 100% 🚀
# Source: https://leetcode.com/problems/intervals-between-identical-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2121_IntervalsBetweenIdenticalElements_Approach1:
    def processIndices(self, indices: List[int], ans: List[int]) -> None:
        current = sum(indices)
        prev = 0
        n = len(indices)
        for i in range(n):
            current += (indices[i] - prev) * (2 * i - n)
            ans[indices[i]] = current
            prev = indices[i]

    def getDistances(self, nums: List[int]) -> List[int]:
        dict = {}
        for i, num in enumerate(nums):
            dict.setdefault(num, []).append(i)
        ans = [0] * len(nums)
        for indices in dict.values():
            self.processIndices(indices, ans)
        return ans
