# Problem: Maximum Element After Decreasing and Rearranging
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach2:
    def maximumElementAfterDecrementingAndRearranging(self, arr: List[int]) -> int:
        n = len(arr)
        counts = [0] * (n + 1)

        for num in arr:
            counts[min(num, n)] += 1

        ans = 1
        for num in range(2, n + 1):
            ans = min(ans + counts[num], num)

        return ans
