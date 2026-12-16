# Problem: Reduce Array Size to The Half
# Approach: Python3 | Detailed Max-Heap Solution🔥🔥
# Source: https://leetcode.com/problems/reduce-array-size-to-the-half/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1338_ReduceArraySizeToTheHalf:
    def minSetSize(self, arr: List[int]) -> int:
        heap = []
        target = len(arr) // 2
        freq = {}
        for num in arr:
            freq[num] = freq.get(num, 0) + 1

        for count in freq.values():
            heapq.heappush(heap, -count)

        res = 0
        while heap and target > 0:
            count = heapq.heappop(heap)
            res += 1
            target += count
        return res
