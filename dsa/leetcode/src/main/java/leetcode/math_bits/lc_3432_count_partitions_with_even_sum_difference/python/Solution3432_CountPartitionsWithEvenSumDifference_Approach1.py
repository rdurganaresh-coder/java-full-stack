# Problem: Count Partitions with Even Sum Difference
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-partitions-with-even-sum-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3432_CountPartitionsWithEvenSumDifference_Approach1:
    def countPartitions(self, nums: List[int]) -> int:
        totalSum = sum(nums)
        return len(nums) - 1 if totalSum % 2 == 0 else 0
