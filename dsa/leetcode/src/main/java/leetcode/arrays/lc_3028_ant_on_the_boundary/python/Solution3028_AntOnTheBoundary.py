# Problem: Ant on the Boundary
# Approach: 😼 Running Sum: Beginner Friendly with Diagram
# Source: https://leetcode.com/problems/ant-on-the-boundary/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3028_AntOnTheBoundary:
    def returnToBoundaryCount(self, nums):
        # Intuition: position after step i is the sum of nums[0..i]
        n = len(nums)
        r = 0
        for i in range(n):
            # Recompute position from scratch
            pos = 0
            for j in range(i + 1):
                pos += nums[j]
            if pos == 0:
                r += 1
        return r
