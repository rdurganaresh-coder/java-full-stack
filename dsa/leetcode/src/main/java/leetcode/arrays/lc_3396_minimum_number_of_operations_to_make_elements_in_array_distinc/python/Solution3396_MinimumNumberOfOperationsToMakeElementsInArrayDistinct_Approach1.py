# Problem: Minimum Number of Operations to Make Elements in Array Distinct
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach1:
    def minimumOperations(self, nums: List[int]) -> int:
        def check_unique(start):
            seen = set()
            for num in nums[start:]:
                if num in seen:
                    return False
                seen.add(num)
            return True

        ans = 0
        for i in range(0, len(nums), 3):
            if check_unique(i):
                return ans
            ans += 1
        return ans
