# Problem: Beautiful Towers II
# Approach: 🏗️ Beautiful Towers II | How to form Mountains/Towers Efficiently | Monotonic Stack | 
# Source: https://leetcode.com/problems/beautiful-towers-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2866_BeautifulTowersIi_Approach1:
    def maximumSumOfHeights(self, maxHeights: List[int]) -> int:
        n = len(maxHeights)
        left, right = [0]*n, [0]*n
        stk = []
        for i in range(n):
            while stk and maxHeights[stk[-1]] > maxHeights[i]:
                stk.pop()
            left[i] = (i+1)*maxHeights[i] if not stk else left[stk[-1]] + (i-stk[-1])*maxHeights[i]
            stk.append(i)
        stk = []
        for i in range(n-1, -1, -1):
            while stk and maxHeights[stk[-1]] > maxHeights[i]:
                stk.pop()
            right[i] = (n-i)*maxHeights[i] if not stk else right[stk[-1]] + (stk[-1]-i)*maxHeights[i]
            stk.append(i)
        return max(left[i]+right[i]-maxHeights[i] for i in range(n))
