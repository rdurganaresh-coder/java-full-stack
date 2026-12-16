# Problem: Rotated Digits
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/rotated-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0788_RotatedDigits_Approach3:
    def rotatedDigits(self, n: int) -> int:
        count = 0

        for i in range(1, n + 1):
            num = i
            isValid = True
            hasChange = False

            while num > 0:
                digit = num % 10

                if digit in [3, 4, 7]:
                    isValid = False
                    break

                if digit in [2, 5, 6, 9]:
                    hasChange = True

                num //= 10

            if isValid and hasChange:
                count += 1

        return count
