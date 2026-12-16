# Problem: Sum of Subarray Ranges
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/sum-of-subarray-ranges/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2104_SumOfSubarrayRanges_Approach1:
    def subArrayRanges(self, nums: List[int]) -> int:
        n = len(nums)
        answer = 0

        for left in range(n):
            min_val, max_val = math.inf, -math.inf
            for right in range(left, n):
                max_val = max(max_val, nums[right])
                min_val = min(min_val, nums[right])
                answer += max_val - min_val

        return answer
