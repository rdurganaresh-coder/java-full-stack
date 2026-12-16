# Problem: Most Frequent Number Following Key In an Array
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/most-frequent-number-following-key-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution2190_MostFrequentNumberFollowingKeyInAnArray_Approach1:
    def mostFrequent(self, nums: list[int], key: int) -> int:
        counts = Counter()
        for i in range(len(nums) - 1):
            if nums[i] == key:
                counts[nums[i + 1]] += 1
        res = max(counts, key=counts.get)
        return res
