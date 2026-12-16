# Problem: Minimum Operations to Make Array Sum Divisible by K
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach1:
    def minOperations(self, nums: List[int], k: int) -> int:
        return sum(nums) % k
