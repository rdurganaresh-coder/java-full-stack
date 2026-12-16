# Problem: Split a String in Balanced Strings
# Approach: Beats 100 % 🏆. C++ || python3. With explanation🔥
# Source: https://leetcode.com/problems/split-a-string-in-balanced-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1221_SplitAStringInBalancedStrings:
    def balancedStringSplit(self, s: str) -> int:
        l, r = 0, 0
        res = 0
        for c in s:
            if c == 'R': r += 1
            if c == 'L': l += 1
            if l == r: res += 1
        return res
