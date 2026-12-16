# Problem: Distribute Elements Into Two Arrays I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/distribute-elements-into-two-arrays-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3069_DistributeElementsIntoTwoArraysI_Approach1:
    def resultArray(self, nums: List[int]) -> List[int]:
        arr1 = [nums[0]]
        arr2 = [nums[1]]
        for i in range(2, len(nums)):
            if arr1[-1] > arr2[-1]:
                arr1.append(nums[i])
            else:
                arr2.append(nums[i])
        return arr1 + arr2
