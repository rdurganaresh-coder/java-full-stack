# Problem: Count Non-Decreasing Subarrays After K Operations
# Approach: ✅ Just Add Water | Sliding Window + Monotonic Deque | One Pass
# Source: https://leetcode.com/problems/count-non-decreasing-subarrays-after-k-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3420_CountNonDecreasingSubarraysAfterKOperations_Approach2:
    def countNonDecreasingSubarrays(self, nums: list[int], k: int) -> int:
        starts = deque()  # where each plateau starts, left to right
        ans, water, r = 0, 0, len(nums) - 1
        for l in reversed(range(len(nums))):
            x = nums[l]
            while starts and nums[starts[0]] <= x:  # x floods the plateau that starts at starts[0]
                s = starts.popleft()
                end = starts[0] if starts else r + 1
                water += (x - nums[s]) * (end - s)
            starts.appendleft(l)
            while water > k:  # the right end leaves with its water
                water -= nums[starts[-1]] - nums[r]
                if starts[-1] == r:
                    starts.pop()
                r -= 1
            ans += r - l + 1
        return ans
