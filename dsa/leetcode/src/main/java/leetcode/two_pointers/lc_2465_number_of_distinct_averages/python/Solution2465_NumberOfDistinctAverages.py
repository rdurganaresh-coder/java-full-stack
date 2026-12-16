# Problem: Number of Distinct Averages
# Approach: Two Pointers 🔥🔥🔥 | Beats 100% 🚀 | Easy to Understand 🧠
# Source: https://leetcode.com/problems/number-of-distinct-averages/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2465_NumberOfDistinctAverages:
    def distinctAverages(self, nums: List[int]) -> int:
        res = set()
        nums = sorted(nums)
        left , right = 0 , len(nums) - 1
        while left < right:
            res.add(((nums[left] + nums[right]) / 2))
            left += 1
            right -= 1
        return len(res)
