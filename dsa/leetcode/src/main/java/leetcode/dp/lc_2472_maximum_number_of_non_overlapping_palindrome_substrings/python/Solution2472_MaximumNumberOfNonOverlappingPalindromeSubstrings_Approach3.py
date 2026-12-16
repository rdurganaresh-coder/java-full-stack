# Problem: Maximum Number of Non-overlapping Palindrome Substrings
# Approach: Greedy | Sliding Window | Two-Pointers | Palindrome Core | Beats 100%
# Source: https://leetcode.com/problems/maximum-number-of-non-overlapping-palindrome-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2472_MaximumNumberOfNonOverlappingPalindromeSubstrings_Approach3:

    def maxPalindromes(self, s: str, k: int) -> int:

        n = len(s)

        if k == 1: return n


        res = i = 0


        while i <= n - k:

            for d in (k, k + 1):

                if i + d <= n and s[i : i + d] == s[i : i + d][::-1]:

                    res += 1

                    i += d

                    break

            else:

                i += 1


        return res
