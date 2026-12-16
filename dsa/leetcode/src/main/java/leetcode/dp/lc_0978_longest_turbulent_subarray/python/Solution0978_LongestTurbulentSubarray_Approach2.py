# Problem: Longest Turbulent Subarray
# Approach: Python3 | Sliding Window | Linear time🔥
# Source: https://leetcode.com/problems/longest-turbulent-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0978_LongestTurbulentSubarray_Approach2:
    def maxTurbulenceSize(self, arr: List[int]) -> int:
        left = 0
        res = 1
        n = len(arr)
        for right in range(1, n):
            if arr[right-1] == arr[right]:
                res = max(res, 1)
                left = right
            elif right+1 < n and not (arr[right-1] < arr[right] > arr[right+1]) and not (arr[right-1] > arr[right] < arr[right+1]):
                res = max(right - left + 1, res)
                left = right
            else:
                res = max(right-left+1, res)
        return res
