# Problem: Maximum Element After Decreasing and Rearranging
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1846_MaximumElementAfterDecreasingAndRearranging_Approach1:
    def maximumElementAfterDecrementingAndRearranging(self, arr: List[int]) -> int:
        arr.sort()
        ans = 1
        for i in range(1, len(arr)):
            if arr[i] >= ans + 1:
                ans += 1

        return ans
