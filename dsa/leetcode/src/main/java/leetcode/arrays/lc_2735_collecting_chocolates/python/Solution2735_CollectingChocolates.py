# Problem: Collecting Chocolates
# Approach: Try All Rotations with Rolling Minimum
# Source: https://leetcode.com/problems/collecting-chocolates/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2735_CollectingChocolates:
    def minCost(self, nums: List[int], x: int) -> int:
        n = len(nums)

        INF = 10**30
        ans = INF
        mn = [INF] * n

        for k in range(n):
            s = 0
            for i in range(n):
                mn[i] = min(mn[i], nums[(i + k) % n])
                s += mn[i]
            ans = min(ans, s + k * x)

        return ans
