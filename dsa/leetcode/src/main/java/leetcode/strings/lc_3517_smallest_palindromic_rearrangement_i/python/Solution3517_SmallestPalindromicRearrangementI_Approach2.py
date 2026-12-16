# Problem: Smallest Palindromic Rearrangement I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/smallest-palindromic-rearrangement-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3517_SmallestPalindromicRearrangementI_Approach2:
    def smallestPalindrome(self, s: str) -> str:
        partition = len(s) // 2
        bucket = [0] * 26

        for i in range(partition):
            bucket[ord(s[i]) - 97] += 1

        left = "".join(
            [chr(i + 97) * bucket[i] for i in range(26) if bucket[i] > 0]
        )

        mid = s[partition] if len(s) % 2 != 0 else ""
        right = left[::-1]

        return left + mid + right
