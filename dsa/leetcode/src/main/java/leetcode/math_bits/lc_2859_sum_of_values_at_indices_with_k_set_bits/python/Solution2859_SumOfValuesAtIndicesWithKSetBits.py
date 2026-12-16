# Problem: Sum of Values at Indices With K Set Bits
# Approach: Popcount Each Index by Halving | C++ Java Python JS
# Source: https://leetcode.com/problems/sum-of-values-at-indices-with-k-set-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2859_SumOfValuesAtIndicesWithKSetBits:
    def sumIndicesWithKSetBits(self, nums: List[int], k: int) -> int:
        n, ans = len(nums), 0
        for i in range(n):
            x = i
            cnt = 0
            while x != 0:
                if x % 2 == 1:
                    cnt += 1
                x //= 2
            if cnt == k:
                ans += nums[i]
        return ans
