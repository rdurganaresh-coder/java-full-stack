# Problem: Maximum Difference by Remapping a Digit
# Approach: Python | easy solution 😁😁
# Source: https://leetcode.com/problems/maximum-difference-by-remapping-a-digit/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2566_MaximumDifferenceByRemappingADigit_Approach3:
    def minMaxDifference(self, num: int) -> int:
        s = str(num)

        max_s = s
        for ch in s:
            if ch != '9':
                max_s = s.replace(ch, '9')
                break

        min_s = s
        for ch in s:
            if ch != '0':
                min_s = s.replace(ch, '0')
                break

        return int(max_s) - int(min_s)
