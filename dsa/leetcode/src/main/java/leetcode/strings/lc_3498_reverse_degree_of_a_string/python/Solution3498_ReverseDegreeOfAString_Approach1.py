# Problem: Reverse Degree of a String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/reverse-degree-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3498_ReverseDegreeOfAString_Approach1:
    def reverseDegree(self, s: str) -> int:
        ans = 0
        for i, ch in enumerate(s, start=1):
            ans += (26 - (ord(ch) - ord("a"))) * i
        return ans
