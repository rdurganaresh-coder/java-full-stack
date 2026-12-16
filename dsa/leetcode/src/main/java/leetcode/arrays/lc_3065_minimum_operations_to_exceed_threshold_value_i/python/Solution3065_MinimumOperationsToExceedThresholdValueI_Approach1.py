# Problem: Minimum Operations to Exceed Threshold Value I
# Approach:  ✅💯🔥Simple Code📌🚀| 🔥✔️Easy to understand🎯 | 🎓🧠Beginner friendly🔥
# Source: https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach1:
    def minOperations(self, nums, k):
        count = 0
        for num in nums:
            if num < k:
                count += 1
        return count
