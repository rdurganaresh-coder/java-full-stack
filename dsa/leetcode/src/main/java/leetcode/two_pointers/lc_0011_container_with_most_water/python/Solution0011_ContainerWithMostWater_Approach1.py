# Problem: Container With Most Water
# Approach: 【Video】Simple Two Pointer Solution
# Source: https://leetcode.com/problems/container-with-most-water/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0011_ContainerWithMostWater_Approach1:
    def maxArea(self, height: List[int]) -> int:
        max_area = 0
        left = 0
        right = len(height) - 1

        while left < right:
            max_area = max(max_area, (right - left) * min(height[left], height[right]))

            if height[left] < height[right]:
                left += 1
            else:
                right -= 1

        return max_area
