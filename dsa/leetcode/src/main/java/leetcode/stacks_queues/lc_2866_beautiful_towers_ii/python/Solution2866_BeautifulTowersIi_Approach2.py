# Problem: Beautiful Towers II
# Approach: monotonic stack
# Source: https://leetcode.com/problems/beautiful-towers-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2866_BeautifulTowersIi_Approach2:
    def maximumSumOfHeights(self, heights: List[int]) -> int:
        stack = []
        n = len(heights)
        left = [0] * n
        total = 0

        # Left pass
        for i in range(n):
            count = 1
            while stack and stack[-1][0] > heights[i]:
                h, c = stack.pop()
                total -= h * c
                count += c
            stack.append([heights[i], count])
            total += heights[i] * count
            left[i] = total

        # Right pass + combine
        stack.clear()
        total = 0
        result = 0
        for i in reversed(range(n)):
            count = 1
            while stack and stack[-1][0] > heights[i]:
                h, c = stack.pop()
                total -= h * c
                count += c
            stack.append([heights[i], count])
            total += heights[i] * count
            result = max(result, total + left[i] - heights[i])

        return result
