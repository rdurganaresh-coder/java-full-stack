# Problem: Count Special Subsequences
# Approach: Most detailed explanation to this problem based on a sophmore at lac college I am dumb like chimp
# Source: https://leetcode.com/problems/count-special-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import bisect
class Solution3404_CountSpecialSubsequences_Approach1:
    def numberOfSubsequences(self, nums: List[int]) -> int:
        n = len(nums)
        count = 0
        pq_map = defaultdict(list)
        rs_map = defaultdict(list)
        for p in range(n):
            for q in range(p + 2, n):  # q - p > 1
                product = round(nums[p] / nums[q], 7)
                pq_map[product].append((p, q))
        for r in range(n):
            for s in range(r + 2, n):  # s - r > 1
                product =round( nums[s] / nums[r], 7)
                rs_map[product].append(r)
        for product in pq_map:
            if product in rs_map:
                pq_pairs = pq_map[product]
                rs_map[product].sort()
                for p, q in pq_pairs:
                    # Binary search for the first valid r > q + 2
                    idx = bisect.bisect_right(rs_map[product], q + 1)
                    count += len(rs_map[product]) - idx  
        return count
