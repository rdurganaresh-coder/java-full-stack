# Problem: Total Appeal of A String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/total-appeal-of-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2262_TotalAppealOfAString_Approach1:
    def appealSum(self, s: str) -> int:
        last = [-1] * 26
        n = len(s)
        ans = 0
        for i in range(n):
            c = ord(s[i]) - ord("a")
            ans += (i - last[c]) * (n - i)
            last[c] = i
        return ans
