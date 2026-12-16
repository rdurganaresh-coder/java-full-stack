# Problem: Range Frequency Queries
# Approach: Python solution
# Source: https://leetcode.com/problems/range-frequency-queries/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class RangeFreqQuery:
    def __init__(self, nums: List[int]):
        self.indexes = defaultdict(list)

        for index, num in enumerate(nums):
            self.indexes[num].append(index)

    def bound_index(self, target: int, num: int) -> int:
        indexes = self.indexes[num]
        freq, left, right = 0, 0, len(indexes)

        while left < right:
            mid = (left + right) // 2

            if indexes[mid] < target:
                left = mid + 1
            else:
                right = mid

        return left

    def query(self, left: int, right: int, num: int) -> int:
        start = self.bound_index(left, num)
        end = self.bound_index(right + 1, num)

        return end - start
