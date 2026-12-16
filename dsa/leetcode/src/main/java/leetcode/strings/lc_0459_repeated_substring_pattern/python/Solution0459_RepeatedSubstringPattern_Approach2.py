# Problem: Repeated Substring Pattern
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/repeated-substring-pattern/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0459_RepeatedSubstringPattern_Approach2:
    def repeatedSubstringPattern(self, s: str) -> bool:
        return s in (s + s)[1:-1]
