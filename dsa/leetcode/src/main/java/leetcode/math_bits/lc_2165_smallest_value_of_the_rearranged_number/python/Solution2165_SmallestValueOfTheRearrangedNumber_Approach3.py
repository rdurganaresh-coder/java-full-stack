# Problem: Smallest Value of the Rearranged Number
# Approach: 🔢🧊 "Smallest Number Rearrangement" — Minimize by Sorting Digits 🧊🔢
# Source: https://leetcode.com/problems/smallest-value-of-the-rearranged-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2165_SmallestValueOfTheRearrangedNumber_Approach3:
    def smallestNumber(self, num: int) -> int:
        if num == 0:
            return 0

        digits = list(str(abs(num)))
        if num < 0:
            digits.sort(reverse=True)
            return -int(''.join(digits))
        else:
            digits.sort()
            if digits[0] != '0':
                return int(''.join(digits))
            for i in range(1, len(digits)):
                if digits[i] != '0':
                    digits[0], digits[i] = digits[i], digits[0]
                    break
            return int(''.join(digits))
