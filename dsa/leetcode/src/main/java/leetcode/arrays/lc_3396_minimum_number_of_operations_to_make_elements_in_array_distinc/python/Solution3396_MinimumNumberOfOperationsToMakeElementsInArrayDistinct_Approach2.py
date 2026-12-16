# Problem: Minimum Number of Operations to Make Elements in Array Distinct
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2:
    def minimumOperations(self, nums: List[int]) -> int:
        seen = [False] * 128
        for i in range(len(nums) - 1, -1, -1):
            if seen[nums[i]]:
                return i // 3 + 1
            seen[nums[i]] = True
        return 0
