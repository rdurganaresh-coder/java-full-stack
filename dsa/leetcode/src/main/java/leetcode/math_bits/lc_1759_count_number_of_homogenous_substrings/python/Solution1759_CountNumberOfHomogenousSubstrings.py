# Problem: Count Number of Homogenous Substrings
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-number-of-homogenous-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1759_CountNumberOfHomogenousSubstrings:
    def countHomogenous(self, s: str) -> int:
        ans = 0
        curr_streak = 0
        MOD = 10 ** 9 + 7

        for i in range(len(s)):
            if i == 0 or s[i] == s[i - 1]:
                curr_streak += 1
            else:
                curr_streak = 1

            ans = (ans + curr_streak) % MOD

        return ans
