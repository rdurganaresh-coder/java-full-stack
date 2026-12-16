# Problem: Minimum Number of Increments on Subarrays to Form a Target Array
# Approach: Beats 99% | Explained
# Source: https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3:
    def minNumberOperations(self, target: List[int]) -> int:
        res = prev = 0
        for x in target:
            if x > prev:
                res += x - prev
            prev = x
        return res
