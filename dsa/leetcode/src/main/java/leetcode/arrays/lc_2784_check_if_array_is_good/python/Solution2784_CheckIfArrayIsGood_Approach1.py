# Problem: Check if Array is Good
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/check-if-array-is-good/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2784_CheckIfArrayIsGood_Approach1:
    def isGood(self, nums: List[int]) -> bool:
        nums.sort()
        n = len(nums) - 1
        for i in range(n):
            if nums[i] != i + 1:
                return False
        return nums[n] == n
