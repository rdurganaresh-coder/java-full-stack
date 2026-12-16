# Problem: Longest Binary Subsequence Less Than or Equal to K
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach1:
    def longestSubsequence(self, s: str, k: int) -> int:
        sm = 0
        cnt = 0
        bits = k.bit_length()
        for i, ch in enumerate(s[::-1]):
            if ch == "1":
                if i < bits and sm + (1 << i) <= k:
                    sm += 1 << i
                    cnt += 1
            else:
                cnt += 1
        return cnt
