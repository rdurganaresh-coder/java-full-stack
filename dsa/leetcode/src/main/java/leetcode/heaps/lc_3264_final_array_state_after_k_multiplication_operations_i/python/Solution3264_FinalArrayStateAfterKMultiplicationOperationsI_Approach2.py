# Problem: Final Array State After K Multiplication Operations I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2:
    def getFinalState(self, nums: List[int], k: int, multiplier: int):
        pq = [(val, i) for i, val in enumerate(nums)]
        heapify(pq)

        for _ in range(k):
            _, i = heappop(pq)
            nums[i] *= multiplier
            heappush(pq, (nums[i], i))

        return nums
