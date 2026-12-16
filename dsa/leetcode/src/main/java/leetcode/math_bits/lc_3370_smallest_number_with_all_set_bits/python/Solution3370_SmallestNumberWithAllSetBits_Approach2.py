# Problem: Smallest Number With All Set Bits
# Approach: 🤖 Elegant solution using binary knowledge + alternate faster one
# Source: https://leetcode.com/problems/smallest-number-with-all-set-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3370_SmallestNumberWithAllSetBits_Approach2:
    def smallestNumber(self, n: int) -> int:
        while n & (n + 1):
            n |= n + 1
        return n
