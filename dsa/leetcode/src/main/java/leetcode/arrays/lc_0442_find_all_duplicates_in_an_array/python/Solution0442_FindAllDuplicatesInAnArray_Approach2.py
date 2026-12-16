# Problem: Find All Duplicates in an Array
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/find-all-duplicates-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0442_FindAllDuplicatesInAnArray_Approach2:
    def findDuplicates(self, nums: List[int]) -> List[int]:
        res = []

        for n in nums:
            n = abs(n)
            if nums[n - 1] < 0:
                res.append(n)
            nums[n - 1] = -nums[n - 1]
        
        return res
