# Problem: Maximize Sum Of Array After K Negations
# Approach: 🍵 Chill Explanation || Simple & Easy || Java | C++ | Python
# Source: https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1005_MaximizeSumOfArrayAfterKNegations_Approach1:
    def largestSumAfterKNegations(self, nums: List[int], k: int) -> int:
        nums.sort(key=abs, reverse=True)

        sum_val = 0
        for i in range(len(nums)):
            if nums[i] < 0 and k > 0:
                nums[i] = -nums[i]
                k -= 1
            sum_val += nums[i]

        if k % 2 == 1:
            sum_val -= 2 * abs(nums[-1])

        return sum_val
