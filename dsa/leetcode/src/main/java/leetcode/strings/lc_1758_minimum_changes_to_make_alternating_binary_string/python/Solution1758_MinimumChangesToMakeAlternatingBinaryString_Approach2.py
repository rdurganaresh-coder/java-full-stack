# Problem: Minimum Changes To Make Alternating Binary String
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-changes-to-make-alternating-binary-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1758_MinimumChangesToMakeAlternatingBinaryString_Approach2:
    def minOperations(self, s: str) -> int:
        start0 = 0

        for i in range(len(s)):
            if i % 2 == 0:
                if s[i] == "1":
                    start0 += 1
            else:
                if s[i] == "0":
                    start0 += 1

        return min(start0, len(s) - start0)
