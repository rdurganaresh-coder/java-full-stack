# Problem: Form Array by Concatenating Subarrays of Another Array
# Approach: Simple Python Solution | Beats 100% | O(N*M) & O(1)
# Source: https://leetcode.com/problems/form-array-by-concatenating-subarrays-of-another-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray:
    def canChoose(self, groups: List[List[int]], nums: List[int]) -> bool:
        i, j = 0, 0
        while i < len(nums):
            if groups[j] == nums[i:i+len(groups[j])]:
                i += len(groups[j])
                j += 1
                if j == len(groups):
                    return True
            else:
                i += 1
        return False
