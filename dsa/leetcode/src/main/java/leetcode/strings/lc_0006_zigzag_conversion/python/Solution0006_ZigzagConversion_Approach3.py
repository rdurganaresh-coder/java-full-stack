# Problem: Zigzag Conversion
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/zigzag-conversion/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0006_ZigzagConversion_Approach3:
    def convert(self, s: str, numRows: int) -> str:
        if numRows == 1 or numRows >= len(s):
            return s

        res = [""] * numRows

        index = 0
        step = 1
        for c in s:
            res[index] += c
            if index == 0:
                step = 1
            elif index == numRows - 1:
                step = -1
            index += step

        return "".join(res)
