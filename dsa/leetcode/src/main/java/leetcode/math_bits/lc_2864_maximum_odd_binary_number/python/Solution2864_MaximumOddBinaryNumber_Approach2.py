# Problem: Maximum Odd Binary Number
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-odd-binary-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2864_MaximumOddBinaryNumber_Approach2:
    def maximumOddBinaryNumber(self, s: str) -> str:
        # Get n and ones_cnt
        n = len(s)
        ones_cnt = s.count('1')

        # Construct the resulting string
        return '1' * (ones_cnt - 1) + '0' * (n - ones_cnt) + '1'
