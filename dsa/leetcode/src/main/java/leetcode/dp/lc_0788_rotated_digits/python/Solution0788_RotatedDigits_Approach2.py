# Problem: Rotated Digits
# Approach: One-Liner Brute Force with Digit Checks | Explained
# Source: https://leetcode.com/problems/rotated-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0788_RotatedDigits_Approach2:
    def rotatedDigits(self, n: int) -> int:
        return sum(
            any(c in '2569' for c in s) and not any(c in '347' for c in s)
            for s in map(str, range(1, n+1))
        )
