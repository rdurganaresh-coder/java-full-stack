# Problem: Minimum Number of Flips to Make the Binary String Alternating
# Approach: No Prefix Sums, No Arrays, Just Sliding Window with Const Space, 0 ms and Double 100%
# Source: https://leetcode.com/problems/minimum-number-of-flips-to-make-the-binary-string-alternating/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1888_MinimumNumberOfFlipsToMakeTheBinaryStringAlternating_Approach2:
    def minFlips(self, s):
        n = len(s)
        e, o = (n + 1) // 2, n // 2
        x = s[::2].count('1') - s[1::2].count('1')
        r = min(e - x, o + x)
        if n & 1:
            for c in s:
                x = 2 * (ord(c) & 1) - x
                r = min(r, e - x, o + x)
        return r
