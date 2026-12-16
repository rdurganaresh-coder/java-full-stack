# Problem: Divide Array Into Arrays With Max Difference
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach1:
    def divideArray(self, nums: List[int], k: int) -> List[List[int]]:
        nums.sort()
        ans = []
        for i in range(0, len(nums), 3):
            if nums[i + 2] - nums[i] > k:
                return []
            ans.append([nums[i], nums[i + 1], nums[i + 2]])
        return ans
