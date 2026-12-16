# Problem: Minimum Adjacent Swaps to Alternate Parity
# Approach: Minimum Adjacent Swaps Trick
# Source: https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach3:
    def minSwaps(self, nums: List[int]) -> int:
        n = len(nums)

        evens = [i for i,x in enumerate(nums) if x % 2 == 0]
        odds = [i for i,x in enumerate(nums) if x % 2 == 1]

        if abs(len(evens) - len(odds)) > 1:
            return -1

        def calc(start_even):
            swaps = 0
            idx = 0

            for i in range(n):
                if (i % 2 == 0) == start_even:
                    swaps += abs(evens[idx] - i)
                    idx += 1

            return swaps

        res = float('inf')

        if len(evens) >= len(odds):
            res = min(res,calc(True))
        if len(odds) >= len(evens):
            res = min(res,calc(False))

        return res
