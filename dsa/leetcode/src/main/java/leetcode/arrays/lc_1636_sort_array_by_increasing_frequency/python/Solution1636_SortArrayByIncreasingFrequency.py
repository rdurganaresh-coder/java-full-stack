# Problem: Sort Array by Increasing Frequency
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/sort-array-by-increasing-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter


class Solution1636_SortArrayByIncreasingFrequency:
    def frequencySort(self, nums: List[int]) -> List[int]:
        freq = Counter(nums)
        return sorted(nums, key=lambda x: (freq[x], -x))
