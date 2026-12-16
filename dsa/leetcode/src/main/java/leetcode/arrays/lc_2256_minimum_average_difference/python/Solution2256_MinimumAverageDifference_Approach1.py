# Problem: Minimum Average Difference
# Approach: ⚖️ Sliding Balance: Easy Explanation 📷 | Prefix Suffix
# Source: https://leetcode.com/problems/minimum-average-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2256_MinimumAverageDifference_Approach1:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        n = len(nums)
        right_sum = sum(nums)
        left_sum = 0
        min_diff = float('inf')
        best_index = 0

        for i in range(n):
            left_sum += nums[i]
            right_sum -= nums[i]

            left_avg = left_sum // (i + 1)
            right_avg = 0 if i == n - 1 else right_sum // (n - 1 - i)
            diff = abs(left_avg - right_avg)

            if diff < min_diff:
                min_diff = diff
                best_index = i

        return best_index
