# Problem: Maximum Number of Non-overlapping Palindrome Substrings
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-number-of-non-overlapping-palindrome-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach2:
    def maxPalindromes(self, s: str, k: int) -> int:
        def check(l: int, r: int) -> bool:
            while l < r:
                if s[l] != s[r]:
                    return False
                l += 1
                r -= 1
            return True

        n = len(s)
        ans = 0
        start = 0

        for r in range(k - 1, n):
            l = r - k + 1
            if l >= start and check(l, r):
                ans += 1
                start = r + 1
                continue

            l = r - k
            if l >= start and check(l, r):
                ans += 1
                start = r + 1

        return ans
