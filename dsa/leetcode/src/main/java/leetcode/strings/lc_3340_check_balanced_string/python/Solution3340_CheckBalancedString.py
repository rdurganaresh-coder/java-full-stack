# Problem: Check Balanced String
# Approach: Overcomplicated Python Solution🐍(watch to learn smth new)
# Source: https://leetcode.com/problems/check-balanced-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3340_CheckBalancedString:
    def isBalanced(self, num: str) -> bool:
        it, ans = iter(num), 0
        while ((even := next(it, None)) is not None):
            ans += int(even) - (odd := int(next(it, 0)))
        return not ans
