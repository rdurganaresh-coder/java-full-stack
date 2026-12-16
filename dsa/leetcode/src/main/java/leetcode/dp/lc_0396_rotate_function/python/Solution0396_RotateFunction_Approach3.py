# Problem: Rotate Function
# Approach: beats 100% | Dynamic Programming + Math | Brute to optimal | video solution available
# Source: https://leetcode.com/problems/rotate-function/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0396_RotateFunction_Approach3:
    def maxRotateFunction(self, nums: List[int]) -> int:
        n = len(nums)

        total_sum = sum(nums)
        F = sum(i * nums[i] for i in range(n))

        ans = F

        for k in range(1, n):
            F = F + total_sum - n * nums[n - k]
            ans = max(ans, F)

        return ans
