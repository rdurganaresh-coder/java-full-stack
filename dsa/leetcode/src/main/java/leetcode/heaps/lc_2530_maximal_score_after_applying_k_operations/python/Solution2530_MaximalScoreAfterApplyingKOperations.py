# Problem: Maximal Score After Applying K Operations
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximal-score-after-applying-k-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2530_MaximalScoreAfterApplyingKOperations:
    def maxKelements(self, nums: List[int], k: int) -> int:
        max_heap = [-x for x in sorted(nums, reverse=True)[:k]]
        ans = 0

        for _ in range(k):
            max_element = heapq.heappop(max_heap)
            ans -= max_element
            heapq.heappush(max_heap, max_element // 3)

        return ans
