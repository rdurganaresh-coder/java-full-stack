# Problem: Sequential Digits
# Approach: ✅✅Beats 100.00% | Enumeration + Sorting | O(1)
# Source: https://leetcode.com/problems/sequential-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1291_SequentialDigits_Approach3:
    def sequentialDigits(self, low: int, high: int) -> List[int]:
        res = []
        for i in range(1, 10):
            num = i
            for j in range(i + 1, 10):
                num = num * 10 + j
                if low <= num <= high:
                    res.append(num)
        res.sort()
        return res
