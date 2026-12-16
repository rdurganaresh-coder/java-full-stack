# Problem: Triangle
# Approach: ⚡||Bottom-Up DP Magic || Look at My Solution, Won’t Disappoint|| Beginner-Friendly ||⚡
# Source: https://leetcode.com/problems/triangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0120_Triangle_Approach3:
    def minimumTotal(self, triangle: List[List[int]]) -> int:
        for i in range(len(triangle) - 2, -1, -1):
            for j in range(len(triangle[i])):
                triangle[i][j] += min(triangle[i+1][j], triangle[i+1][j+1])
        return triangle[0][0]
