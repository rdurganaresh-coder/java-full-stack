# Problem: Largest Perimeter Triangle
# Approach: Largest Perimeter Triangle || Greedy || Sliding Window || Beats 100%
# Source: https://leetcode.com/problems/largest-perimeter-triangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0976_LargestPerimeterTriangle_Approach2:
    def largestPerimeter(self, nums: List[int]) -> int:
        minVal = min(nums)
        maxVal = max(nums)

        freq = [0] * (maxVal - minVal + 1)
        for x in nums:
            freq[x - minVal] += 1

        idx = 0
        for v in range(maxVal, minVal - 1, -1):
            while freq[v - minVal] > 0:
                nums[idx] = v
                idx += 1
                freq[v - minVal] -= 1

        for i in range(len(nums) - 2):
            if nums[i + 1] + nums[i + 2] > nums[i]:
                return nums[i] + nums[i + 1] + nums[i + 2]
        return 0
