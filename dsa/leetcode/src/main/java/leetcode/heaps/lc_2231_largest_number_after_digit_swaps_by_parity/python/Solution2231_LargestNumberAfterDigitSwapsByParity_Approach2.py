# Problem: Largest Number After Digit Swaps by Parity
# Approach: Largest Number After Digit Swaps by Parity
# Source: https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2231_LargestNumberAfterDigitSwapsByParity_Approach2:
    def largestInteger(self, num: int) -> int:
        digits = [int(d) for d in str(num)]

        odd = sorted([d for d in digits if d % 2 == 1],reverse=True)
        even = sorted([d for d in digits if d % 2 == 0],reverse=True)

        res = []
        odd_idx,even_idx = 0,0

        for d in digits:
            if d % 2 == 1:
                res.append(odd[odd_idx])
                odd_idx += 1
            else:
                res.append(even[even_idx])
                even_idx += 1

        return int(''.join(map(str,res)))
