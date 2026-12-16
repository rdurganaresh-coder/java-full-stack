# Problem: Maximum Length Substring With Two Occurrences
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1:
    def maximumLengthSubstring(self, s: str) -> int:
        n = len(s)
        res = 0
        for left in range(n):
            count = [0] * 26
            for right in range(left, n):
                ch = ord(s[right]) - ord("a")
                count[ch] += 1
                if count[ch] > 2:
                    break
                res = max(res, right - left + 1)
        return res
