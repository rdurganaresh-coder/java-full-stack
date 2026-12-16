# Problem: Minimum Adjacent Swaps to Alternate Parity
# Approach: Python | Greedy + Even/Odd Index Mapping | O(n) Time & Space
# Source: https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach2:
    def minSwaps(self, nums: List[int]) -> int:
        even, odd = [], []
        for i, n in enumerate(nums):
            if n%2 == 0: even.append(i)
            else: odd.append(i)
        if abs(len(even)-len(odd)) > 1: return -1

        def swaps(start):
            swp = 0
            evn = even.copy()
            ods = odd.copy()
            for i in range(len(nums)):
                if start:
                    if i%2 == 0: swp += abs(i-evn.pop(0))
                    else: swp += abs(i-ods.pop(0))
                else:
                    if i%2 == 0: swp += abs(i-ods.pop(0))
                    else: swp += abs(i-evn.pop(0))
            return swp//2

        if len(even) == len(odd): return min(swaps(True), swaps(False))
        elif len(even) > len(odd): return swaps(True)
        else: return swaps(False)
