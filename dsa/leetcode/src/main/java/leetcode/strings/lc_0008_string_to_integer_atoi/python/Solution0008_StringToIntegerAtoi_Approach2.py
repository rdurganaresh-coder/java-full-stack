# Problem: String to Integer (atoi)
# Approach: [Beats 100% 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/string-to-integer-atoi/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0008_StringToIntegerAtoi_Approach2:
    def myAtoi(self, s: str) -> int:
        s = s.strip()  # Remove leading/trailing spaces
        if not s:
            return 0

        sign, i, res = 1, 0, 0

        # Check for sign
        if s[0] == '-':
            sign = -1
            i += 1
        elif s[0] == '+':
            i += 1

        while i < len(s) and s[i].isdigit():
            res = res * 10 + int(s[i])

            # Handle overflow
            if sign * res > 2**31 - 1:
                return 2**31 - 1
            if sign * res < -2**31:
                return -2**31

            i += 1

        return sign * res
