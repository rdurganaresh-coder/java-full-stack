# Problem: Largest Perimeter Triangle
# Approach: python 3  ||  geometry, w/ explanation  ||  T/S: 90% / 99%
# Source: https://leetcode.com/problems/largest-perimeter-triangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0976_LargestPerimeterTriangle_Approach3:
    def largestPerimeter(self, nums: list[int]) -> int:

        n = len(nums) - 2
        nums.sort(reverse = True)

        for i in range(n):
         if nums[i] < nums[i + 1] + nums[i + 2]:
            return nums[i] + nums[i + 1] + nums[i + 2]

        return 0
