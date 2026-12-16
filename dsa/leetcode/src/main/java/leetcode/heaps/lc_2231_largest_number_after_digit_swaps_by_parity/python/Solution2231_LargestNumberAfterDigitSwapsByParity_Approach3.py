# Problem: Largest Number After Digit Swaps by Parity
# Approach: Beats 100% simple Python code🏎️
# Source: https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2231_LargestNumberAfterDigitSwapsByParity_Approach3:
    def largestInteger(self, num: int) -> int:
        if num<10:
            return num

        digits = [int(n) for n in str(num)]
        evens = [n for n in digits if n%2==0]
        odds = [n for n in digits if n%2]

        evens.sort(reverse = True)
        odds.sort(reverse = True)
        ans = []

        for n in digits:
            if n%2:
                ans.append(odds.pop(0))
            else:
                ans.append(evens.pop(0))


        return int("".join(str(i) for i in ans))
