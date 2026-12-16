# Problem: Make Sum Divisible by P
# Approach: ✅ EXPLAINED ✅ ⚡ C++, JAVA, PYTHON, RUST, JAVASCRIPT⚡
# Source: https://leetcode.com/problems/make-sum-divisible-by-p/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1590_MakeSumDivisibleByP_Approach3(object):
    def minSubarray(self, nums, p):
        total = sum(nums)
        target = total % p
        if target == 0:
            return 0

        mp = {0: -1}
        prefix = 0
        res = len(nums)

        for i, x in enumerate(nums):
            prefix = (prefix + x) % p
            need = (prefix - target + p) % p

            if need in mp:
                res = min(res, i - mp[need])

            mp[prefix] = i

        return -1 if res == len(nums) else res
