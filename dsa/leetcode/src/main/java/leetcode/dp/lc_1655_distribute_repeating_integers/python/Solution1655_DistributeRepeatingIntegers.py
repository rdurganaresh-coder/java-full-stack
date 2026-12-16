# Problem: Distribute Repeating Integers
# Approach: Distribute Repeating Integers — Backtracking & Frequency Allocation Optimization.
# Source: https://leetcode.com/problems/distribute-repeating-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter, defaultdict

class Solution1655_DistributeRepeatingIntegers:
    def canDistribute(self, nums: List[int], quantity: List[int]) -> bool:
        quantity.sort(reverse=True)
        freqCounts = defaultdict(int, Counter(Counter(nums).values()))
        def backtrack(i: int = 0) -> bool:
            if i == len(quantity):
                return True

            for freq, count in list(freqCounts.items()):
                if freq >= quantity[i] and count > 0:
                    freqCounts[freq] -= 1
                    freqCounts[freq - quantity[i]] += 1
                    if backtrack(i + 1):
                        return True
                    freqCounts[freq] += 1
                    freqCounts[freq - quantity[i]] -= 1

            return False

        return backtrack()
