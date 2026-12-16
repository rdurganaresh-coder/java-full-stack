# Problem: Maximum Difference Between Increasing Elements
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-difference-between-increasing-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2016_MaximumDifferenceBetweenIncreasingElements_Approach1:
    def maximumDifference(self, nums: List[int]) -> int:
        n = len(nums)
        ans, premin = -1, nums[0]

        for i in range(1, n):
            if nums[i] > premin:
                ans = max(ans, nums[i] - premin)
            else:
                premin = nums[i]

        return ans
