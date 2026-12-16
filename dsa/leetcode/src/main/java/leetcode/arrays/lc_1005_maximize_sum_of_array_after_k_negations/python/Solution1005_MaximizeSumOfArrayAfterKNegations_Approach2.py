# Problem: Maximize Sum Of Array After K Negations
# Approach: Very simple and easy to understand.
# Source: https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1005_MaximizeSumOfArrayAfterKNegations_Approach2:
    def largestSumAfterKNegations(self, nums: List[int], k: int) -> int:
        heapq.heapify(nums)
        for _ in range(k):
            smallest = heapq.heappop(nums)
            heapq.heappush(nums, -smallest)
        return sum(nums)
