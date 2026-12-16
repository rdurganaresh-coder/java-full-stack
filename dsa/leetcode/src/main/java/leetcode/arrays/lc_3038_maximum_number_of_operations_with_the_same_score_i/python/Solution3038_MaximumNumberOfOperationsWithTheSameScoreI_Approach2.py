# Problem: Maximum Number of Operations With the Same Score I
# Approach: Simple Simulation
# Source: https://leetcode.com/problems/maximum-number-of-operations-with-the-same-score-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3038_MaximumNumberOfOperationsWithTheSameScoreI_Approach2:
    def maxOperations(self, nums: List[int]) -> int:
        res, score = 1, nums[0] + nums[1]
        for i in range(2, len(nums) - 1, 2):
            if nums[i] + nums[i + 1] != score:
                break
            res += 1
        return res
