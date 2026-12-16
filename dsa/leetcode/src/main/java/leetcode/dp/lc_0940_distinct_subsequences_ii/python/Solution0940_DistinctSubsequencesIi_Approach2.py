# Problem: Distinct Subsequences II
# Approach:  Character DP | Duplicate Tracking | No Extra Space | Beats 100%
# Source: https://leetcode.com/problems/distinct-subsequences-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0940_DistinctSubsequencesIi_Approach2:

   MOD = 10**9 + 7

   def distinctSubseqII(self, s: str) -> int:

       tot = 0

       dp = [0] * 26


       for c in s:

           c = ord(c) - 97

           new = tot + 1 - dp[c]

           tot = (tot + new) % self.MOD

           dp[c] = (dp[c] + new) % self.MOD


       return tot
