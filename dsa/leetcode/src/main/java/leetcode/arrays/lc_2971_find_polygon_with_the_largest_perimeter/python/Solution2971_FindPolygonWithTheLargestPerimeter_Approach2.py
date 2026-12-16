# Problem: Find Polygon With the Largest Perimeter
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/find-polygon-with-the-largest-perimeter/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Time complexity O(nlogn)
class Solution2971_FindPolygonWithTheLargestPerimeter_Approach2:
    def largestPerimeter(self, nums: List[int]) -> int:
        nums.sort()
        res = -1
        total = 0

        for n in nums:
            if total > n:
                res = total + n
            total += n
        
        return res

# Time complexity O(n + 30logn) ~ O(n)
class Solution2971_FindPolygonWithTheLargestPerimeter_Approach2:
    def largestPerimeter(self, nums: List[int]) -> int:
        curSum = sum(nums)
        heapq._heapify_max(nums)

        while nums and curSum <= nums[0] * 2:
            curSum -= heapq._heappop_max(nums)
            
        return curSum if len(nums) > 2 else -1
