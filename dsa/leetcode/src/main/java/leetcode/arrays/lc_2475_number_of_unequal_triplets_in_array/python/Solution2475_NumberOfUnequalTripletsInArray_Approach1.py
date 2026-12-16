# Problem: Number of Unequal Triplets in Array
# Approach: Beats 100% || Unordered Map || Beginner friendly Explanation
# Source: https://leetcode.com/problems/number-of-unequal-triplets-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2475_NumberOfUnequalTripletsInArray_Approach1:
    def unequalTriplets(self, nums):
        from collections import Counter
        freq = Counter(nums)
        n = len(nums)
        leftTotal = 0
        totalCountValidTriplets = 0
        for val, currentFreq in freq.items():
            rightTotal = n - currentFreq - leftTotal
            totalCountValidTriplets += leftTotal * currentFreq * rightTotal
            leftTotal += currentFreq
        return totalCountValidTriplets
