# Problem: Find Triangular Sum of an Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-triangular-sum-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2221_FindTriangularSumOfAnArray_Approach1:
    def triangularSum(self, nums: List[int]) -> int:
        while len(nums) > 1:
            new_nums = list()
            for i in range(len(nums) - 1):
                new_nums.append((nums[i] + nums[i + 1]) % 10)
            nums = new_nums
        return nums[0]
