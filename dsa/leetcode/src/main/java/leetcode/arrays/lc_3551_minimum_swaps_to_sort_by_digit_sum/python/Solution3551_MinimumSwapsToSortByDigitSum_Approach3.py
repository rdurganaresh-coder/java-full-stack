# Problem: Minimum Swaps to Sort by Digit Sum
# Approach: ✅ Send Every Value Home | Sort + Cycle Decomposition | O(nlogn) | Beats 100%
# Source: https://leetcode.com/problems/minimum-swaps-to-sort-by-digit-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3551_MinimumSwapsToSortByDigitSum_Approach3:
    def minSwaps(self, nums: List[int]) -> int:
        digit_sum = lambda x: sum(map(int, str(x)))
        rank = {x: k for k, x in enumerate(sorted(nums, key=lambda x: (digit_sum(x), x)))}  # final position of each value
        home = [rank[x] for x in nums]  # where the value at each position must go

        swaps = 0
        for i in range(len(home)):
            while home[i] != i:  # send the value at i home, take that spot's value in exchange
                j = home[i]
                home[i], home[j] = home[j], home[i]
                swaps += 1

        return swaps
