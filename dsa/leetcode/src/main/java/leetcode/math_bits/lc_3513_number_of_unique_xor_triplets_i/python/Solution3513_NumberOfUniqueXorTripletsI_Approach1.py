# Problem: Number of Unique XOR Triplets I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-unique-xor-triplets-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3513_NumberOfUniqueXorTripletsI_Approach1:
    def uniqueXorTriplets(self, nums: List[int]) -> int:
        n = len(nums)
        if n <= 2:
            return n
        ans = 1
        while ans <= n:
            ans <<= 1
        return ans
