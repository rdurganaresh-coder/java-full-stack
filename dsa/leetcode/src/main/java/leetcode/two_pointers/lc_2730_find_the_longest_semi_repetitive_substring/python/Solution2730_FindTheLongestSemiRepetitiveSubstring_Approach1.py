# Problem: Find the Longest Semi-Repetitive Substring
# Approach: Simple Sliding window approach. C++ | Python
# Source: https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2730_FindTheLongestSemiRepetitiveSubstring_Approach1:
    def longestSemiRepetitiveSubstring(self, s: str) -> int:
        if len(s) == 1:
            return 1

        l, r, ans, cnt = 0, 1, 0, 0

        while r < len(s):
            cnt += (s[r] == s[r-1])

            while l <= r and cnt > 1:
                cnt -= (s[l] == s[l+1])
                l += 1

            ans = max(ans, r - l + 1)
            r += 1

        return ans
