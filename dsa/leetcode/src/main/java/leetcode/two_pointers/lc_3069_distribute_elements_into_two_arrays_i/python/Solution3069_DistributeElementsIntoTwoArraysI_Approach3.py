# Problem: Distribute Elements Into Two Arrays I
# Approach: Branchless loop |beats 100%
# Source: https://leetcode.com/problems/distribute-elements-into-two-arrays-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3069_DistributeElementsIntoTwoArraysI_Approach3:
    def resultArray(self, nums: List[int]) -> List[int]:
        A=([nums[0]], [nums[1]])
        for x in nums[2:]:
            A[A[0][-1]<=A[1][-1]].append(x)
        return A[0]+A[1]
