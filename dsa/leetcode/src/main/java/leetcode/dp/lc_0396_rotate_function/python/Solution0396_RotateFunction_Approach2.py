# Problem: Rotate Function
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/rotate-function/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0396_RotateFunction_Approach2:
    def maxRotateFunction(self, nums: List[int]) -> int:
        n = len(nums)

        total_sum = 0
        F = 0

        for i in range(n):
            total_sum += nums[i]
            F += i * nums[i]

        result = F

        for k in range(1, n):
            F = F + total_sum - n * nums[n - k]
            result = max(result, F)

        return result
