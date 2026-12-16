# Problem: Smallest Range II
# Approach: Sort + Greedy Partition | Simple Explanation | O(n log n)
# Source: https://leetcode.com/problems/smallest-range-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0910_SmallestRangeIi_Approach3:
    def smallestRangeII(self, nums: List[int], k: int) -> int:
        nums.sort()
        n = len(nums)

        ans = nums[-1] - nums[0]

        for i in range(n - 1):
            high = max(nums[-1] - k, nums[i] + k)
            low = min(nums[0] + k, nums[i + 1] - k)
            ans = min(ans, high - low)

        return ans
