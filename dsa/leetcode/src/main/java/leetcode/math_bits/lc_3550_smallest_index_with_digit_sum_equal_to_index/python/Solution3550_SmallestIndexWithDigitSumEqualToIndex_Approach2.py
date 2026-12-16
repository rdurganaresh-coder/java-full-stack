# Problem: Smallest Index With Digit Sum Equal to Index
# Approach: Nested loop for digit sums|0ms
# Source: https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2:
    def smallestIndex(self, nums: List[int]) -> int:
        for i, x in enumerate(nums):
            digitSum=0
            while x>0:
                x, r=divmod(x, 10)
                digitSum+=r
            if digitSum==i: return i
        return -1
