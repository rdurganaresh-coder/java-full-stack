# Problem: Divide Two Integers
# Approach: 💡Master Bit Manipulation |✅Beats 100%[0ms]
# Source: https://leetcode.com/problems/divide-two-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0029_DivideTwoIntegers_Approach2:
    def divide(self, dividend: int, divisor: int) -> int:
        # Handle overflow
        if dividend == -2**31 and divisor == -1:
            return 2**31 - 1

        a, b = abs(dividend), abs(divisor)
        result = 0

        while a >= b:
            temp = b
            multiple = 1

            while a >= (temp << 1):
                temp <<= 1
                multiple <<= 1

            a -= temp
            result += multiple

        # Apply sign
        if (dividend > 0) != (divisor > 0):
            result = -result

        return result
