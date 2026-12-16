# Problem: Substring Matching Pattern
# Approach: Python3 || 4 lines, find, rfind  || T/S: 99% / 88%
# Source: https://leetcode.com/problems/substring-matching-pattern/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3407_SubstringMatchingPattern_Approach1:
    def hasMatch(self, s: str, p: str) -> bool:

        head, tail = p.split('*')                   # <-- 1)

        left, rght = s.find(head), s.rfind(tail)    # <-- 2)
        if left == -1 or rght == -1: return False

        return left + len(head) <= rght             # <-- 3)
