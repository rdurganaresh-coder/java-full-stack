# Problem: Single Element in a Sorted Array
# Approach: 【Video】3 solutions - brute force, bit manipulation and binary search
# Source: https://leetcode.com/problems/single-element-in-a-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0540_SingleElementInASortedArray_Approach1:
    def singleNonDuplicate(self, nums: List[int]) -> int:
        for i in range(0, len(nums) - 1, 2):
            if nums[i] != nums[i + 1]:
                return nums[i]
        return nums[-1]
