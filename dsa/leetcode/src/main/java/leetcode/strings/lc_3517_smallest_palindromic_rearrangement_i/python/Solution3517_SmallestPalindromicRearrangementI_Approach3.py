# Problem: Smallest Palindromic Rearrangement I
# Approach: Sort the First Half and Reverse | Counting Sort | Beats 100%
# Source: https://leetcode.com/problems/smallest-palindromic-rearrangement-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3517_SmallestPalindromicRearrangementI_Approach3:
    def smallestPalindrome(self, s: str) -> str:
        n = len(s)
        freq = Counter(s[:n >> 1])

        half = "".join(c * freq[c] for c in ascii_lowercase)
        mid = s[n >> 1] if n & 1 else ""

        return half + mid + half[::-1]
