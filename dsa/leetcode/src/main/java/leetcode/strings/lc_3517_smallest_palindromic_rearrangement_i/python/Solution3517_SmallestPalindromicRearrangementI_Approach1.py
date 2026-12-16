# Problem: Smallest Palindromic Rearrangement I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/smallest-palindromic-rearrangement-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3517_SmallestPalindromicRearrangementI_Approach1:
    def smallestPalindrome(self, s: str) -> str:
        partition = len(s) // 2

        base = sorted(s[:partition])
        mid = [s[partition]] if len(s) % 2 == 1 else []
        reversed_base = base[::-1]

        return "".join(base + mid + reversed_base)
