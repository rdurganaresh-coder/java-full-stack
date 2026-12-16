# Problem: Count Partitions with Even Sum Difference
# Approach: sum 1 line|beats 100%
# Source: https://leetcode.com/problems/count-partitions-with-even-sum-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3432_CountPartitionsWithEvenSumDifference_Approach2:
    def countPartitions(self, nums: List[int]) -> int:
        return len(nums)-1 if (sum(nums)&1)==0 else 0
