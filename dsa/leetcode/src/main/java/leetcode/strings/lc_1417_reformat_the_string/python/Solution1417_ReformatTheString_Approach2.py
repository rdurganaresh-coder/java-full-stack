# Problem: Reformat The String
# Approach: python3
# Source: https://leetcode.com/problems/reformat-the-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1417_ReformatTheString_Approach2:
    def reformat(self, s: str) -> str:
        letters = [c for c in s if c.isalpha()]
        digits = [c for c in s if c.isdigit()]
        if abs(len(letters) - len(digits)) > 1:
            return ""
        if len(digits) > len(letters):
            letters, digits = digits, letters
        res = ""
        for i in range(len(digits)):
            res += letters[i] + digits[i]
        if len(letters) > len(digits):
            res += letters[-1]
        return res
