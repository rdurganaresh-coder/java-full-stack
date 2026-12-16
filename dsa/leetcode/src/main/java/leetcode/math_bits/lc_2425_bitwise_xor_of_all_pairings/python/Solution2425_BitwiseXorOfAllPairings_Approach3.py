# Problem: Bitwise XOR of All Pairings
# Approach: ✅🔥Beating 100%: Python One-Liner vs. C++ One-Liner Showdown 🚀
# Source: https://leetcode.com/problems/bitwise-xor-of-all-pairings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2425_BitwiseXorOfAllPairings_Approach3:
    def xorAllNums(self, nums1, nums2):
        c1 = len(nums1)
        c2 = len(nums2)
        x1 = 0
        x2 = 0
        if c1 % 2 != 0:
            for i in nums2:
                x2 ^= i
        if c2 % 2 != 0:
            for i in nums1:
                x1 ^= i
        return x1 ^ x2
