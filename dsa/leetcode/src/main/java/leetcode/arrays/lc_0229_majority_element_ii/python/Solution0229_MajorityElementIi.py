# Problem: Majority Element II
# Approach: 【Video】How we think about a solution - Boyer-Moore Majority Vote Algorithm
# Source: https://leetcode.com/problems/majority-element-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0229_MajorityElementIi:
    def majorityElement(self, nums: List[int]) -> List[int]:
        counts = {}
        for num in nums:
            counts[num] = counts.get(num, 0) + 1

        # Find all elements in the hash table that have a count greater than n/3.
        result = []
        for num, count in counts.items():
            if count > len(nums) // 3:
                result.append(num)

        return result
