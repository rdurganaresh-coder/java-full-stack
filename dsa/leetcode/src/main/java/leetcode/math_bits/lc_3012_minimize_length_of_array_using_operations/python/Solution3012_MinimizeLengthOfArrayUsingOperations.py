# Problem: Minimize Length of Array Using Operations
# Approach: Clean optimized | Practice
# Source: https://leetcode.com/problems/minimize-length-of-array-using-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3012_MinimizeLengthOfArrayUsingOperations:
    def minimumArrayLength(self, nums: List[int]) -> int:
        if len(nums) <= 1:
            return len(nums)

        min_val = min(nums)

        for num in nums:
            if num % min_val != 0:
                return 1

        min_count = nums.count(min_val)

        return (min_count +1)//2
