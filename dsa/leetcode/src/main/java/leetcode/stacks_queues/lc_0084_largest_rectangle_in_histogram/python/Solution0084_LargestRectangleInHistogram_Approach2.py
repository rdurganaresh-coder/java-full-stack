# Problem: Largest Rectangle in Histogram
# Approach: [Using Stack🔥] | Beginner Friendly Explanation 🚀 | C++, Java, Python3, JavaScript 💪
# Source: https://leetcode.com/problems/largest-rectangle-in-histogram/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0084_LargestRectangleInHistogram_Approach2:
    def largestRectangleArea(self, heights: List[int]) -> int:
        stack = []
        area = 0
        length = len(heights)

        for i in range(length):
            while stack and heights[i] < heights[stack[-1]]:
                bar = stack.pop()
                pse = stack[-1] if stack else -1
                nse = i
                area = max(area, heights[bar] * (nse - pse - 1))
            stack.append(i)

        while stack:
            bar = stack.pop()
            pse = stack[-1] if stack else -1
            nse = length
            area = max(area, heights[bar] * (nse - pse - 1))

        return area
