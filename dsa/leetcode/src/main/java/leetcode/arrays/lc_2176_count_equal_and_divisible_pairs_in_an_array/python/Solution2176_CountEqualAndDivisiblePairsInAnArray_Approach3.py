# Problem: Count Equal and Divisible Pairs in an Array
# Approach: 🔥🌀 NARUTO VIDEO Clean Logic: Naive to Shikamaru's Brain!🔥🌀 - SIMPLE EASIEST EXPLANATION🧠
# Source: https://leetcode.com/problems/count-equal-and-divisible-pairs-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2176_CountEqualAndDivisiblePairsInAnArray_Approach3:
    def countPairs(self, nums: List[int], k: int) -> int:
        return sum(i < j and nums[i] == nums[j] and (i * j) % k == 0
                   for i in range(len(nums)) for j in range(len(nums)))
