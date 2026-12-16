# Problem: Number of Ways to Paint N × 3 Grid
# Approach: ✅ CLEAN CODE ✅ ⚡ Time: O(N) Space: O(1) ⚡ EXPLAINED
# Source: https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1411_NumberOfWaysToPaintN3Grid_Approach2(object):
    def numOfWays(self, n):
        MOD = 10**9 + 7
        A = B = 6

        for _ in range(2, n + 1):
            A, B = (2*A + 2*B) % MOD, (2*A + 3*B) % MOD

        return (A + B) % MOD
