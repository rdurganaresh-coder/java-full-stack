# Problem: Detect Pattern of Length M Repeated K or More Times
# Approach: 1566. Detect Pattern of Length M Repeated..., Time Complexity: O(N), Space Complexity: O(N)
# Source: https://leetcode.com/problems/detect-pattern-of-length-m-repeated-k-or-more-times/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach1:
    def containsPattern(self, nums, m, k) -> bool:
        len_nums = len(nums)
        nums_str = ','.join([str(n) for n in nums])
        i = 0
        while (i + m < len_nums):
            pattern = ','.join([','.join([str(n) for n in nums[i:i+m]])] * k)
            if (nums_str.find(pattern) >= 0):
                return True
            i += 1

        return False
