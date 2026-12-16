# Problem: Largest Number At Least Twice of Others
# Approach: Largest Number At Least Twice of Others
# Source: https://leetcode.com/problems/largest-number-at-least-twice-of-others/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach1:
    def dominantIndex(self, nums: List[int]) -> int:

        largest = max(nums)
        nums1 = nums.copy()
        nums1.remove(largest)

        for i in range(len(nums1)):
            if largest < nums1[i]*2:
                return -1
                break
        else:
            return nums.index(largest)
