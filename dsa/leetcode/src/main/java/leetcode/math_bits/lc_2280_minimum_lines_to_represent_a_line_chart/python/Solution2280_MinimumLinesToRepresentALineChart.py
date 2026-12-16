# Problem: Minimum Lines to Represent a Line Chart
# Approach: 🚀 Optimized Spline Derivative Analysis
# Source: https://leetcode.com/problems/minimum-lines-to-represent-a-line-chart/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import numpy as np

class Solution2280_MinimumLinesToRepresentALineChart:
    def minimumLines(self, stockPrices: List[List[int]]) -> int:
        n = len(stockPrices)
        if n <= 1: return 0

        # 1. Sort by Day (The independent variable)
        # Standardize the input for spline analysis
        stockPrices.sort()
        pts = np.array(stockPrices, dtype=np.int64)

        # 2. Vectorized Difference (First Derivative)
        # Get dx and dy for every segment in one operation
        diffs = np.diff(pts, axis=0)
        dx = diffs[:, 0]
        dy = diffs[:, 1]

        if len(dx) == 1: return 1

        # 3. Vectorized Slope Transition Detection
        # We compare dy[i]*dx[i-1] with dy[i-1]*dx[i]
        # To do this without a loop, we align the 'current' and 'previous' vectors
        left_side = dy[1:] * dx[:-1]
        right_side = dy[:-1] * dx[1:]

        # 4. Sum the Boolean Discontinuities
        # A change in slope (knot point) occurs where left_side != right_side
        # We add 1 for the very first segment that always exists
        return int(np.sum(left_side != right_side) + 1)
