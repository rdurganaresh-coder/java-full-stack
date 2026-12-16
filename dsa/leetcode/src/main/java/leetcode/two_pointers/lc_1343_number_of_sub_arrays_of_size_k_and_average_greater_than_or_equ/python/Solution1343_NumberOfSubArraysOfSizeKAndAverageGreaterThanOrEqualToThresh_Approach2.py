# Problem: Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold
# Approach: [Python] Fixed-Size Sliding Window | Time: O(n), Space: O(1)
# Source: https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1343_NumberOfSubArraysOfSizeKAndAverageGreaterThanOrEqualToThresh_Approach2:
    def numOfSubarrays(self, arr: List[int], k: int, threshold: int) -> int:
        l = 0
        res = 0
        currSum = 0

        for r in range(len(arr)):
            currSum += arr[r]

            # expand Window until received size of k 
            if r - l + 1 < k:
                continue

            if currSum / k >= threshold:
                res += 1

            # Shrink Window
            currSum -= arr[l]
            l += 1

        return res
