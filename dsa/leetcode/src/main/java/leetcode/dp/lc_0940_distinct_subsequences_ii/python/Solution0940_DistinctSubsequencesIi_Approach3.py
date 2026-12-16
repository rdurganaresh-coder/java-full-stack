# Problem: Distinct Subsequences II
# Approach: ᯓ★ Trust me it's not Hard! • O(N) Time & O(1) Space ⚡︎ Visualization • Simple Explanation! ✈︎
# Source: https://leetcode.com/problems/distinct-subsequences-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0940_DistinctSubsequencesIi_Approach3:
    def distinctSubseqII(self, s):
        n = len(s)
        MOD = 10**9 + 7

        dp = [1] * n
        result = 0

        for i in range(n):

            for j in range(i):
                if s[i] != s[j]:
                    dp[i] = (dp[i] + dp[j]) % MOD

            result = (result + dp[i]) % MOD

        return result
