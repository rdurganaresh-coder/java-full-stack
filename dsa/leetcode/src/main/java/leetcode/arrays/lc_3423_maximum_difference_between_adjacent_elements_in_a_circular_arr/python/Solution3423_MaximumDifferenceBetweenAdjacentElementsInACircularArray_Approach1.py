# Problem: Maximum Difference Between Adjacent Elements in a Circular Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-difference-between-adjacent-elements-in-a-circular-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3423_MaximumDifferenceBetweenAdjacentElementsInACircularArray_Approach1:
    def maxAdjacentDistance(self, nums: List[int]) -> int:
        n = len(nums)
        res = abs(nums[0] - nums[n - 1])
        for i in range(n - 1):
            res = max(res, abs(nums[i] - nums[i + 1]))
        return res
