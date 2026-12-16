# Problem: Add Strings
# Approach: 💯✅BEST SOLUTION🗝️| BEATS 100% 🍨| (C++/Java/Python/Javascript)
# Source: https://leetcode.com/problems/add-strings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0415_AddStrings_Approach2:
    def addStrings(self, num1: str, num2: str) -> str:
        sys.set_int_max_str_digits(10000)
        return str(int(num1)+int(num2))
"""
class Solution0415_AddStrings_Approach2:
    def addStrings(self, num1: str, num2: str) -> str:
        i, j = len(num1) - 1, len(num2) - 1
        carry = 0
        result = []

        while i >= 0 or j >= 0 or carry:
            digit1 = int(num1[i]) if i >= 0 else 0
            digit2 = int(num2[j]) if j >= 0 else 0

            total = digit1 + digit2 + carry
            carry = total // 10

            result.append(str(total % 10))

            i -= 1
            j -= 1

        return ''.join(result[::-1])
"""
