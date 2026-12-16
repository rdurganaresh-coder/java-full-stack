# Problem: Word Pattern
# Approach: Python 3    ||    2 lines, w/ explanation    ||     T/S:  99%  /  84%
# Source: https://leetcode.com/problems/word-pattern/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0290_WordPattern_Approach1:
    def wordPattern(self, pattern: str, s: str) -> bool:

        s = s.split()

        return (len(set(pattern)) ==
                len(set(s)) ==
                len(set(zip_longest(pattern,s))))
