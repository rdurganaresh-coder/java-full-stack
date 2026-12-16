# Problem: Find All Numbers Disappeared in an Array
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0448_FindAllNumbersDisappearedInAnArray_Approach3:
    def findDisappearedNumbers(self, nums: List[int]) -> List[int]:
        for n in nums:
            i = abs(n) - 1
            nums[i] = -1 * abs(nums[i])

        res = []
        for i, n in enumerate(nums):
            if n > 0:
                res.append(i + 1)
        return res
