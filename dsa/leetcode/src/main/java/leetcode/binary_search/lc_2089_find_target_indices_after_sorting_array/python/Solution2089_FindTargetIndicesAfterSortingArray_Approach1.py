# Problem: Find Target Indices After Sorting Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-target-indices-after-sorting-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2089_FindTargetIndicesAfterSortingArray_Approach1:
    def targetIndices(self, nums: List[int], target: int) -> List[int]:
        n = len(nums)
        nums.sort()
        res = []
        for i in range(n):
            if nums[i] == target:
                res.append(i)
        return res
