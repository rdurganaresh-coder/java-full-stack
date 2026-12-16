# Problem: Maximum Number of Operations to Move Ones to the End
# Approach: Greedy
# Source: https://leetcode.com/problems/maximum-number-of-operations-to-move-ones-to-the-end/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3228_MaximumNumberOfOperationsToMoveOnesToTheEnd_Approach3:
    def maxOperations(self, s: str) -> int:
        n = len(s)
        cnt = 0
        ans = 0
        i = 0
        while i < n:
            if s[i] == '0':
                ans += cnt
                while i < n and s[i] != '1':
                    i += 1
            cnt += 1
            i += 1
        return ans
