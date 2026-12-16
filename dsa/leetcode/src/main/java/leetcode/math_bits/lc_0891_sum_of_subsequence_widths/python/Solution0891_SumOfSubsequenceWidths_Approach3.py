# Problem: Sum of Subsequence Widths
# Approach: Python Solution through switching order of summations
# Source: https://leetcode.com/problems/sum-of-subsequence-widths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


def exp(x, y, mod):
    res = 1
    while y > 0:
        if y % 2 == 1:
            res *= x
            res %= mod
        x *= x
        x %= mod
        y >>= 1
    return res

mod = 10 ** 9 + 7
exps = [1]
for _ in range(100000):
    exps.append(exps[-1] << 1)
    exps[-1] %= mod

class Solution0891_SumOfSubsequenceWidths_Approach3:
    def sumSubseqWidths(self, nums: List[int]) -> int:
        nums.sort()
        n = len(nums)
        diffs = [nums[i + 1] - nums[i] for i in range(n - 1)]

        res = exps[n] + 1
        res *= (nums[-1] - nums[0])
        res %= mod
        for i in range(1, n):
            diffs[i - 1] *= (exps[i] + exps[n - i])
            diffs[i - 1] %= mod
        res -= sum(diffs)
        return res % mod
