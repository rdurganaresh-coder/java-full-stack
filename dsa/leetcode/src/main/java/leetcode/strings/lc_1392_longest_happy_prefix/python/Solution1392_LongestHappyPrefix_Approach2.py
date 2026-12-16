# Problem: Longest Happy Prefix
# Approach: 🚀 O(n) KMP Algorithm | Beats 95% | LPS Array with Visual Trace
# Source: https://leetcode.com/problems/longest-happy-prefix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1392_LongestHappyPrefix_Approach2:
    def longestPrefix(self, s: str) -> str:
        n = len(s)
        lps = [0] * n

        i = 0
        j = 1

        while j < n:
            if s[i] == s[j]:
                i += 1
                lps[j] = i
                j += 1
            else:
                if i == 0:
                    lps[j] = 0
                    j += 1
                else:
                    i = lps[i - 1]

        if lps[n - 1] == 0:
            return ""

        start = n - lps[n - 1]
        return s[start:]
