# Problem: Count Number of Special Subsequences
# Approach: Easy solution
# Source: https://leetcode.com/problems/count-number-of-special-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1955_CountNumberOfSpecialSubsequences_Approach2:
    def countSpecialSubsequences(self, nums: List[int]) -> int:
        MOD = 10**9 + 7
        count0 = count1 = count2 = 0

        for num in nums:
            if num == 0:
                count0 = (2 * count0 + 1) % MOD
            elif num == 1:
                count1 = (2 * count1 + count0) % MOD
            elif num == 2:
                count2 = (2 * count2 + count1) % MOD

        return count2
