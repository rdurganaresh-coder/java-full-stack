# Problem: Valid Perfect Square
# Approach: ✅ Fastest Solution | Unique Mathematical Solution | 0 ms runtime | Beat 100% 🚀🌟
# Source: https://leetcode.com/problems/valid-perfect-square/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0367_ValidPerfectSquare_Approach1:
    def isPerfectSquare(self, num: int) -> bool:
        x = num
        while x * x > num:
            x = (x + num // x) // 2
        return x * x == num
