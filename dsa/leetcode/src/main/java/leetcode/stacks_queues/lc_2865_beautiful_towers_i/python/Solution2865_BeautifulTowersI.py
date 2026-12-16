# Problem: Beautiful Towers I
# Approach: 🏗️ Beautiful Towers | How to form Mountains/Towers Efficiently | Monotonic Stack | 
# Source: https://leetcode.com/problems/beautiful-towers-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2865_BeautifulTowersI:
    def maximumSumOfHeights(self, heights: List[int]) -> int:
        n = len(heights)
        left, right = [0]*n, [0]*n
        stk = []
        for i in range(n):
            while stk and heights[stk[-1]] > heights[i]:
                stk.pop()
            left[i] = (i+1)*heights[i] if not stk else left[stk[-1]] + (i-stk[-1])*heights[i]
            stk.append(i)
        stk = []
        for i in range(n-1, -1, -1):
            while stk and heights[stk[-1]] > heights[i]:
                stk.pop()
            right[i] = (n-i)*heights[i] if not stk else right[stk[-1]] + (stk[-1]-i)*heights[i]
            stk.append(i)
        return max(left[i]+right[i]-heights[i] for i in range(n))
