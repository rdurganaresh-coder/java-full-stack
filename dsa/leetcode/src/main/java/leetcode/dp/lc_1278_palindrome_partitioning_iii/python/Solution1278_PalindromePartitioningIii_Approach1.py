# Problem: Palindrome Partitioning III
# Approach: python3
# Source: https://leetcode.com/problems/palindrome-partitioning-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1278_PalindromePartitioningIii_Approach1:
    @lru_cache(None)
    def palindromePartition(self, s: str, k: int) -> int:

        n, ans = len(s), inf

        if n == k: return 0                         # <-- 1)

        if k == 1:                                  # <-- 2)
            return sum(s[i] != s[~i] for i in range(n//2))

        for i in range(n - k + 1):                      # <-- 3)
            sm = (self.palindromePartition(s[:i+1],     1) +
                  self.palindromePartition(s[i+1:], k - 1))

            if sm < ans: ans = sm                   # <-- 4)

        return ans
