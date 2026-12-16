# Problem: Number of Even and Odd Bits
# Approach: [Python3] Simple solutions with explanation (string, bit manipulation)
# Source: https://leetcode.com/problems/number-of-even-and-odd-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2595_NumberOfEvenAndOddBits_Approach2:
    def evenOddBit(self, n: int) -> List[int]:
        ans = [0, 0]

        for idx, val in enumerate(bin(n)[2:][::-1]):
            if idx % 2 == 0 and val == '1':
                ans[0] += 1
            elif idx % 2 == 1 and val == '1':
                ans[1] += 1

        return ans
