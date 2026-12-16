# Problem: Count Number of Texts
# Approach: Knapsack-Like Recursion -- Beginner Friendly 🔥
# Source: https://leetcode.com/problems/count-number-of-texts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2266_CountNumberOfTexts_Approach2:
    def countTexts(self, A: str) -> int:
        MOD = 10 ** 9 + 7

        # index (idx) and consecutive count (csc)
        @cache
        def dfs(idx, csc):
            # an empty string would have 1 solution
            if idx == len(A):
                return 1
            # start a new letter by resetting the count
            ans = dfs(idx+1, 1)

            # make sure more numbers are left (and they match)
            if idx + 1 < len(A) and A[idx + 1] == A[idx]:
                csc_cap = 4 if A[idx] in "79" else 3
                # check that we haven't taken more than 3/4 in a row
                if csc < csc_cap:
                    ans += dfs(idx+1, csc + 1)

            return ans % MOD

        return dfs(0, 1) % MOD
