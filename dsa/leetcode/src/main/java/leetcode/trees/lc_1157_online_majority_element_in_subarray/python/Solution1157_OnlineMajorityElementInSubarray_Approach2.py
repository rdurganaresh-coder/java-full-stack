# Problem: Online Majority Element In Subarray
# Approach: Online Majority Element In Subarray — Segment Tree & Frequency Query Optimization.
# Source: https://leetcode.com/problems/online-majority-element-in-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import bisect
import random
from collections import defaultdict

class MajorityChecker:

    def __init__(self, arr: List[int]):
        self.indices = defaultdict(list)
        for i, val in enumerate(arr):
            self.indices[val].append(i)
        self.arr = arr        

    def query(self, left: int, right: int, threshold: int) -> int:
        # Step 2: Stochastic Sampling (Inspired by Monte Carlo methods)
        # We pick 20 random samples to find a potential majority candidate.
        for _ in range(20):
            candidate = self.arr[random.randint(left, right)]

            # Step 3: Precise Verification (Geometric Boundary Check)
            # Use binary search to find the number of occurrences in the range
            idx_list = self.indices[candidate]
            # Equivalent to finding the "width" of the structure in 1D
            count = bisect.bisect_right(idx_list, right) - bisect.bisect_left(idx_list, left)

            if count >= threshold:
                return candidate

        return -1
