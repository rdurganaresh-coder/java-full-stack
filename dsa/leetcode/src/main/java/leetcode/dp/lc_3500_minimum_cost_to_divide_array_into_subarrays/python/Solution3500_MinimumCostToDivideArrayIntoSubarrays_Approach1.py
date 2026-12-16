# Problem: Minimum Cost to Divide Array Into Subarrays
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        n = len(nums)
        s = [0] * (n + 1)
        c = [0] * (n + 1)
        for i in range(n):
            s[i + 1] = s[i] + nums[i]
            c[i + 1] = c[i] + cost[i]

        f = [0] * (n + 1)
        for i in range(1, n + 1):
            f[i] = min(
                f[j] + s[i] * (c[i] - c[j]) + k * (c[n] - c[j])
                for j in range(i)
            )
        return f[n]
