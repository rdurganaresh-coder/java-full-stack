# Problem: Find All Numbers Disappeared in an Array
# Approach: 【Video】2 solutions - Set and in-place Marking
# Source: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0448_FindAllNumbersDisappearedInAnArray_Approach1:
    def findDisappearedNumbers(self, nums: List[int]) -> List[int]:
        numbers = set(nums)
        res = []

        for n in range(1, len(nums) + 1):
            if n not in numbers:
                res.append(n)

        return res
