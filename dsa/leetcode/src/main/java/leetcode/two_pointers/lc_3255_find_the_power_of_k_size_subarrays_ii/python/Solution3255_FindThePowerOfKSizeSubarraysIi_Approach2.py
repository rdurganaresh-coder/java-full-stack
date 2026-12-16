# Problem: Find the Power of K-Size Subarrays II
# Approach: 🚀 O(n) Solution with Clear Explanation | Sliding Window Approach
# Source: https://leetcode.com/problems/find-the-power-of-k-size-subarrays-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3255_FindThePowerOfKSizeSubarraysIi_Approach2:
    def resultsArray(self, nums: List[int], k: int) -> List[int]:
        l = 0
        r = 0
        res = [-1] * (len(nums) - k + 1)
        while r < len(nums):
            if r > 0 and nums[r - 1] + 1 != nums[r]:
                l = r
            if r - l + 1 >= k:
                res[r - (k - 1)] = nums[r]
            r += 1
        return res
