# Problem: Find Polygon With the Largest Perimeter
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-polygon-with-the-largest-perimeter/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2971_FindPolygonWithTheLargestPerimeter_Approach1:
    def largestPerimeter(self, nums: List[int]) -> int:
        nums.sort()
        previous_elements_sum = 0
        ans = -1
        for num in nums:
            if num < previous_elements_sum:
                ans = num + previous_elements_sum
            previous_elements_sum += num
        return ans
