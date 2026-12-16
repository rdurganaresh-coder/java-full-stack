# Problem: Sequential Digits
# Approach: BEATS 100% | EASY UNDERSTANDING CODE | STRING 
# Source: https://leetcode.com/problems/sequential-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1291_SequentialDigits_Approach2:
    def sequentialDigits(self, low: int, high: int) -> List[int]:
        ans = []

        s = "123456789"
        l = str(low)
        h = str(high)

        for length in range(len(l), len(h) + 1):
            for start in range(0, 10 - length):
                num = int(s[start:start + length])
                if low <= num <= high:
                    ans.append(num)

        return ans
