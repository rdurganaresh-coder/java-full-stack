# Problem: Array Partition
# Approach: ❤ Easy, Fast & Understandable Python Solution
# Source: https://leetcode.com/problems/array-partition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0561_ArrayPartition_Approach2:
    def arrayPairSum(self, nums: List[int]) -> int:
        nums.sort()
        totalsum=0
        l = len(nums)
        for i in range(0,l,2):
            totalsum += nums[i]
        return totalsum
