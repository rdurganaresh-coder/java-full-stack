# Problem: Count Partitions with Even Sum Difference
# Approach: Python in really easy way, check total is even or not
# Source: https://leetcode.com/problems/count-partitions-with-even-sum-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3432_CountPartitionsWithEvenSumDifference_Approach3:
    def countPartitions(self, nums: List[int]) -> int:
        n = len(nums)
        total = sum(nums)
        if total % 2 == 0:
            return n - 1
        return 0
