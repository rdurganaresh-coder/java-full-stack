# Problem: Maximum Difference by Remapping a Digit
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-difference-by-remapping-a-digit/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2566_MaximumDifferenceByRemappingADigit_Approach1:
    def minMaxDifference(self, num: int) -> int:
        s = str(num)
        t = s
        pos = 0
        while pos < len(s) and s[pos] == "9":
            pos += 1
        if pos < len(s):
            s = s.replace(s[pos], "9")
        t = t.replace(t[0], "0")
        return int(s) - int(t)
