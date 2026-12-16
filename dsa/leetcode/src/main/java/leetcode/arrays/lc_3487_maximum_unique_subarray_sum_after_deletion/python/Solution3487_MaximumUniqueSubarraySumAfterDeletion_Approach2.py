# Problem: Maximum Unique Subarray Sum After Deletion
# Approach: Double Pass to Single Pass Code Transit, Diagram - Dry Runs, NO GPT || Easy, Intuit Code [Beginner]
# Source: https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2:
    def maxSum(self, nums: List[int]) -> int:

        # check if all are negative
        mn = float('-inf')
        pos = False
        for val in nums:
            if val > 0:
                pos = True
                break
            mn = max(mn, val)

        if not pos:
            return mn

        # else answer will always a positive number or 0
        seen = set()
        sum_ = 0

        for val in nums:
            if val >= 0:
                if val not in seen:
                    if val >= 0:
                        sum_ += val
                seen.add(val)

        return sum_
