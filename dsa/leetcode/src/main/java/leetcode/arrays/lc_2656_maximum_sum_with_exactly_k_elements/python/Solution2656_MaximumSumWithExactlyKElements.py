# Problem: Maximum Sum With Exactly K Elements
# Approach: 😼 O(n log n) -> O(n+k) -> O(n) full walk-through :)
# Source: https://leetcode.com/problems/maximum-sum-with-exactly-k-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2656_MaximumSumWithExactlyKElements:
    def maximizeSum(self, nums, k):
        heap = [-c for c in nums]
        heapq.heapify(heap)
        r = 0
        for i in range(k):
            m = -heapq.heappop(heap)
            r += m
            heapq.heappush(heap, -(m + 1))
        return r
