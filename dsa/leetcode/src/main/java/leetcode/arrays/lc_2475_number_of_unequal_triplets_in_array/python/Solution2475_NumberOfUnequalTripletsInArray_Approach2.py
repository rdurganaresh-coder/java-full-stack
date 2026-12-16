# Problem: Number of Unequal Triplets in Array
# Approach: O(n), beats 100%
# Source: https://leetcode.com/problems/number-of-unequal-triplets-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2475_NumberOfUnequalTripletsInArray_Approach2:
    def unequalTriplets(self, nums: List[int]) -> int:
        counts = Counter(nums)
        result = 0
        left = 0
        for num in counts.keys():
            right = len(nums) - counts[num] - left
            result += left * counts[num] * right
            left += counts[num]
        return result
