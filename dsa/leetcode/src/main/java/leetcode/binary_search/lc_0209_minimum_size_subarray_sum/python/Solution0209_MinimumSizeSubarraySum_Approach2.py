# Problem: Minimum Size Subarray Sum
# Approach: 【Video】Sliding Window Solution
# Source: https://leetcode.com/problems/minimum-size-subarray-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0209_MinimumSizeSubarraySum_Approach2:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        min_len = float("inf")
        left = 0
        cur_sum = 0

        for right in range(len(nums)):
            cur_sum += nums[right]

            while cur_sum >= target:
                if right - left + 1 < min_len:
                    min_len = right - left + 1
                cur_sum -= nums[left]
                left += 1

        return min_len if min_len != float("inf") else 0
