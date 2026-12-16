# Problem: Permutations IV
# Approach: [Python] Value by Value
# Source: https://leetcode.com/problems/permutations-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3470_PermutationsIv_Approach2:
    def permute(self, N, K):
        ans = []
        vals = list(range(1, N + 1))
        want = 1

        for t in range(N):
            ways = factorial(N - 1 - t >> 1) * factorial(N - t >> 1)

            for i, v in enumerate(vals):
                if v % 2 != want and (t or N % 2):
                    continue
                if K <= ways:
                    break
                K -= ways
            else:
                return []

            ans.append(vals.pop(i))
            want = ans[-1] & 1 ^ 1

        return ans
