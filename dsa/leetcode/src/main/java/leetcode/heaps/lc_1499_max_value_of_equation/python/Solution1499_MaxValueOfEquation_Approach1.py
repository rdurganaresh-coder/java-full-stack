# Problem: Max Value of Equation
# Approach: Best Solution | 4 - Approach | Well Explained | Java |
# Source: https://leetcode.com/problems/max-value-of-equation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1499_MaxValueOfEquation_Approach1:
    def findMaxValueOfEquation(self, points: List[List[int]], k: int) -> int:
        n = len(points)
        ans = float('-inf')

        for i in range(n - 1):
            for j in range(i + 1, n):
                if abs(points[i][0] - points[j][0]) <= k:
                    sum_value = points[i][1] + points[j][1] + abs(points[i][0] - points[j][0])
                    ans = max(ans, sum_value)

        return ans
