# Problem: Check if The Number is Fascinating
# Approach: Hash Table + Bit Manipulation
# Source: https://leetcode.com/problems/check-if-the-number-is-fascinating/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2729_CheckIfTheNumberIsFascinating_Approach2:
    def isFascinating(self, n: int) -> bool:
        n1 = n << 1
        n2 = (n << 1) + n
        n = str(n) + str(n1) + str(n2)

        freq = Counter(n)
        if '0' in freq:
            return False
        for i in freq:
            if freq[i] == 0 or freq[i] > 1:
                return False

        return True
