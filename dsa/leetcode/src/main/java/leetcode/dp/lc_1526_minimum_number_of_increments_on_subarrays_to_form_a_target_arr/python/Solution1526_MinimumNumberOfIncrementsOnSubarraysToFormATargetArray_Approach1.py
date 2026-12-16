# Problem: Minimum Number of Increments on Subarrays to Form a Target Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1:
    def minNumberOperations(self, target: List[int]) -> int:
        n = len(target)
        ans = target[0]
        for i in range(1, n):
            ans += max(target[i] - target[i - 1], 0)
        return ans
