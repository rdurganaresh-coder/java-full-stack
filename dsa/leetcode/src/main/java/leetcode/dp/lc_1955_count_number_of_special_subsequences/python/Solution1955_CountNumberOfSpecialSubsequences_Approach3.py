# Problem: Count Number of Special Subsequences
# Approach: 1955. Count Number of Special Subsequences
# Source: https://leetcode.com/problems/count-number-of-special-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1955_CountNumberOfSpecialSubsequences_Approach3:
    def countSpecialSubsequences(self, nums):
        MOD = 10**9 + 7

        x, y, z = 0, 0, 0
        zeros_seen = 0

        for item in nums:
            if item == 0:
                zeros_seen = (zeros_seen * 2 + 1) % MOD
            elif item == 1:
                y = (y * 2 + zeros_seen) % MOD
            elif item == 2:
                z = (z * 2 + y) % MOD

        return z
