# Problem: Smallest Range II
# Approach: Beats 100% || MOST OPTIMAL SOLUTION || C++ || Python || JAVA
# Source: https://leetcode.com/problems/smallest-range-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0910_SmallestRangeIi_Approach2:
    def smallestRangeII(self, nums: list[int], k: int) -> int:
        n = len(nums)
        if n == 1:
            return 0

        nums.sort()
        res = nums[-1] - nums[0]  # Initial max - min difference

        for i in range(n - 1):
            maxi = max(nums[-1] - k, nums[i] + k)
            mini = min(nums[0] + k, nums[i + 1] - k)
            res = min(res, maxi - mini)

        return res
