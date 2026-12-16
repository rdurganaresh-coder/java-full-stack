# Problem: Minimum Moves to Equal Array Elements II
# Approach: ✅ All You Need Is the Median | Proof | Sort → O(n) Quickselect | Beats 100%
# Source: https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0462_MinimumMovesToEqualArrayElementsIi_Approach1:
    def minMoves2(self, nums: List[int]) -> int:
        def quickselect(a, k):
            while True:
                if len(a) <= 1:
                    return a[0]
                p = random.choice(a)
                lo = [x for x in a if x < p]
                if k < len(lo):
                    a = lo
                    continue
                hi = [x for x in a if x > p]
                if k >= len(a) - len(hi):
                    k -= len(a) - len(hi)
                    a = hi
                    continue
                return p  # pivot sits at position k

        med = quickselect(nums, len(nums) // 2)
        return sum(abs(x - med) for x in nums)
