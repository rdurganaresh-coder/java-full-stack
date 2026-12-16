# Problem: Reformat The String
# Approach: Easy solution
# Source: https://leetcode.com/problems/reformat-the-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1417_ReformatTheString_Approach1:
    def reformat(self, s: str) -> str:
        letters = []
        digits = []

        # Separate letters and digits
        for char in s:
            if char.isdigit():
                digits.append(char)
            else:
                letters.append(char)

        # Check the counts of letters and digits
        if abs(len(letters) - len(digits)) > 1:
            return ""

        # We will start with the type that has more characters
        result = []
        if len(letters) > len(digits):
            long_list, short_list = letters, digits
        else:
            long_list, short_list = digits, letters

        # Interleave the characters
        for i in range(len(long_list)):
            result.append(long_list[i])
            if i < len(short_list):
                result.append(short_list[i])

        return ''.join(result)
