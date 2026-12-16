# Problem: Trapping Rain Water
# Approach: 🚀 Best Optimal Solution | O(n) | O(1) | Java | C++ | Python | JavaScript
# Source: https://leetcode.com/problems/trapping-rain-water/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0042_TrappingRainWater_Approach2:
    def trap(self, height):

        start = 0
        end = len(height) - 1

        leftMax = 0
        rightMax = 0
        totalWater = 0

        while start < end:

            leftMax = max(leftMax, height[start])
            rightMax = max(rightMax, height[end])

            if leftMax < rightMax:
                totalWater += leftMax - height[start]
                start += 1
            else:
                totalWater += rightMax - height[end]
                end -= 1

        return totalWater
