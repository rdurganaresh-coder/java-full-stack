# Problem: Maximum Number of Distinct Elements After Operations
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach1:
    def maxDistinctElements(self, nums: List[int], k: int) -> int:
        nums.sort()

        cnt = 0
        prev = -math.inf

        for num in nums:
            curr = min(max(num - k, prev + 1), num + k)
            if curr > prev:
                cnt += 1
                prev = curr

        return cnt
