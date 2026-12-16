# Problem: Maximum Product After K Increments
# Approach: Easy Solution for 2233. Maximum Product After K Increments Using a MinHeap
# Source: https://leetcode.com/problems/maximum-product-after-k-increments/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2233_MaximumProductAfterKIncrements_Approach2:
    def maximumProduct(self, nums: List[int], k: int) -> int:
        heapq.heapify(nums)
        while k:
            k -= 1
            heapq.heappush(nums, heapq.heappop(nums) + 1)

        res = 1
        for num in nums:
            res *= num
            res %= 10**9 + 7
        return res
