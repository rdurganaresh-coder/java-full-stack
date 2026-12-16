# Problem: Largest Perimeter Triangle
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/largest-perimeter-triangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0976_LargestPerimeterTriangle_Approach1:
    def largestPerimeter(self, A):
        A.sort()
        for i in range(len(A) - 3, -1, -1):
            if A[i] + A[i + 1] > A[i + 2]:
                return A[i] + A[i + 1] + A[i + 2]
        return 0
