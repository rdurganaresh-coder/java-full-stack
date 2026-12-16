# Problem: Repeated Substring Pattern
# Approach: 【Video】2 solutions
# Source: https://leetcode.com/problems/repeated-substring-pattern/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0459_RepeatedSubstringPattern_Approach1:
    def repeatedSubstringPattern(self, s: str) -> bool:
        n = len(s)
        for i in range(1, n // 2 + 1):
            if n % i == 0 and s[:i] * (n // i) == s:
                return True

        return False
