# Problem: Count Hills and Valleys in an Array
# Approach: Single Pass || Linear Time, Constant Space || Two-Pointers || Beginner-Friendly solutions 
# Source: https://leetcode.com/problems/count-hills-and-valleys-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2210_CountHillsAndValleysInAnArray_Approach2:
    def countHillValley(self, nums: List[int]) -> int:
        count = 0
        left = 0

        for i in range(1, len(nums) - 1):
            if nums[i] != nums[i + 1]:
                if (nums[i] > nums[left] and nums[i] > nums[i + 1]) or \
                   (nums[i] < nums[left] and nums[i] < nums[i + 1]):
                    count += 1
                left = i

        return count
