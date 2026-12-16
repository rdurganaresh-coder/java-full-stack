# Problem: Longest Binary Subsequence Less Than or Equal to K
# Approach: Simple Greedy Approach!
# Source: https://leetcode.com/problems/longest-binary-subsequence-less-than-or-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2311_LongestBinarySubsequenceLessThanOrEqualToK_Approach3:
    def longestSubsequence(self, s: str, k: int) -> int:
        res = cur = 0
        for c in reversed(s):
            if c == '0': 
                res += 1
            else:
                if cur + (1 << res) <= k:
                    cur += 1 << res
                    res += 1
        return res
