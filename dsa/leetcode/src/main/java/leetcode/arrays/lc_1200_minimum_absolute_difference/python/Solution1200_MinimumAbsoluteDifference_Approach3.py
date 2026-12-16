# Problem: Minimum Absolute Difference
# Approach: Optimized Sorting Approach with Simulation | O(NlogN) | O(1)
# Source: https://leetcode.com/problems/minimum-absolute-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1200_MinimumAbsoluteDifference_Approach3:
    def minimumAbsDifference(self, arr: List[int]) -> List[List[int]]:
        arr.sort()
        min_diff = float('inf')
        result = []

        for i in range(len(arr) - 1):
            curr_diff = arr[i+1] - arr[i]
            if curr_diff < min_diff:
                min_diff = curr_diff
                result = [[arr[i], arr[i+1]]]
            elif curr_diff == min_diff:
                result.append([arr[i], arr[i+1]])

        return result
