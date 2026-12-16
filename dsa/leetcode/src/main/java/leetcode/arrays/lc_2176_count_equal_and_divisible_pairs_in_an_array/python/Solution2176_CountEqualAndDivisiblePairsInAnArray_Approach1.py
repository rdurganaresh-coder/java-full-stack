# Problem: Count Equal and Divisible Pairs in an Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach1:
    def countPairs(self, nums: List[int], k: int) -> int:
        n = len(nums)
        res = 0  # number of pairs meeting the requirements
        for i in range(n - 1):
            for j in range(i + 1, n):
                if (i * j) % k == 0 and nums[i] == nums[j]:
                    res += 1
        return res
