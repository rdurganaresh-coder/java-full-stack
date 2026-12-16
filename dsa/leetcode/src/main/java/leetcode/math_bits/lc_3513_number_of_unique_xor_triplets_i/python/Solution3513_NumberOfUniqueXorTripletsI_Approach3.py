# Problem: Number of Unique XOR Triplets I
# Approach: ✅100% Observation ✨| O(n) | Simple Idea That Solves the Entire Problem
# Source: https://leetcode.com/problems/number-of-unique-xor-triplets-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3513_NumberOfUniqueXorTripletsI_Approach3:
    def uniqueXorTriplets(self, nums: List[int]) -> int:
        n = len(nums)

        if n <= 2:
            return n

        mask = 0
        for num in nums:
            mask |= num

        return mask + 1
