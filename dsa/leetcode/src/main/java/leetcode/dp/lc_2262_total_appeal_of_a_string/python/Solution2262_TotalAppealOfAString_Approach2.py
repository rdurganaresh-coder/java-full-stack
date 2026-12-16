# Problem: Total Appeal of A String
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/total-appeal-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2262_TotalAppealOfAString_Approach2:
    def appealSum(self, s: str) -> int:
        last = [-1] * 26
        ans = 0
        total = 0
        for i, ch in enumerate(s):
            c = ord(ch) - ord("a")
            total += i - last[c]
            ans += total
            last[c] = i
        return ans
