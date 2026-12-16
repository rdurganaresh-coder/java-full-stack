# Problem: Add Strings
# Approach: simple solution
# Source: https://leetcode.com/problems/add-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0415_AddStrings_Approach1:
    def addStrings(self, num1: str, num2: str) -> str:
        i, j, carry = len(num1) - 1, len(num2) - 1, 0
        result = ""

        while i >= 0 or j >= 0 or carry:
            d1 = int(num1[i]) if i >= 0 else 0
            d2 = int(num2[j]) if j >= 0 else 0
            total = d1 + d2 + carry
            carry = total // 10
            result = str(total % 10) + result
            i -= 1
            j -= 1
        return result
