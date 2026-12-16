# Problem: Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold
# Approach: Python3 | Sliding window🔥
# Source: https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach1:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        res = 0
        left = 0
        total = 0
        for right in range(len(arr)):
            total += arr[right]
            if right-left+1 == k:
                if total / k >= threshold:
                    res += 1
                total -= arr[left]
                left += 1
        return res
