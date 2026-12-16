# Problem: Maximum Length Substring With Two Occurrences
# Approach: Sliding Window | Freq. Array | Bit Manipulation | Beats 100% T&S
# Source: https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3:
    def maximumLengthSubstring(self, s: str) -> int:
        res = l = 0
        fq = defaultdict(int)

        for r, ch in enumerate(s):
            fq[ch] += 1
            while fq[ch] > 2:
                fq[s[l]] -= 1
                l += 1

            res = max(res, r - l + 1)

        return res
