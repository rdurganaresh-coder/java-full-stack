# Problem: Find Indices With Index and Value Difference I
# Approach: Brute Force With j From i + d | C++ Java Python JS
# Source: https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3:
    def findIndices(
        self, nums: List[int], indexDifference: int, valueDifference: int
    ) -> List[int]:
        iD, vD = indexDifference, valueDifference
        n = len(nums)
        ans = [-1, -1]
        for i in range(n):
            for j in range(i + iD, n):
                if abs(nums[i] - nums[j]) >= vD:
                    ans[0] = i
                    ans[1] = j
                    return ans
        return ans
