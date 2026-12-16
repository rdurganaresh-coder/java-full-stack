# Problem: First Letter to Appear Twice
# Approach: Very Simple 100ms Solution !!!!
# Source: https://leetcode.com/problems/first-letter-to-appear-twice/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2351_FirstLetterToAppearTwice:
    def repeatedCharacter(self, s: str) -> str:
        sett = set()
        for i in s:
            if i not in sett:
                sett.add(i)
            else:
                return i
