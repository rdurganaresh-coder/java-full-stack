# Problem: Latest Time by Replacing Hidden Digits
# Approach: Optimal Solution in Python, Java, C# (Beats 100%)
# Source: https://leetcode.com/problems/latest-time-by-replacing-hidden-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1736_LatestTimeByReplacingHiddenDigits_Approach2:
    def maximumTime(self, time: str) -> str:

        result = ""

        # Add first digit
        if time[0] == '?':
            if time[1] in "456789":
                result += "1"
            else:
                result += '2'
        else:
            result += time[0]

        # Second digit
        if time[1] == "?":
            if result[0] == "2":
                result += '3'
            else:
                result += '9'
        else:
            result += time[1]

        result += ":"

        # Third digit
        if time[3] == "?":
            result += "5"
        else:
            result += time[3]

        if time[4] == "?":
            result += "9"
        else:
            result += time[4]

        return result
