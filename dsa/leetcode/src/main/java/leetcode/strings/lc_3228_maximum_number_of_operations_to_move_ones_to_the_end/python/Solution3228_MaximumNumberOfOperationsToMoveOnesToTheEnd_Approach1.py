# Problem: Maximum Number of Operations to Move Ones to the End
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach1:
    def maxOperations(self, s: str) -> int:
        count_one = 0
        ans = 0
        i = 0
        while i < len(s):
            if s[i] == "0":
                while i + 1 < len(s) and s[i + 1] == "0":
                    i += 1
                ans += count_one
            else:
                count_one += 1
            i += 1
        return ans
