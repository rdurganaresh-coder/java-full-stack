# Problem: Count the Number of Special Characters I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-the-number-of-special-characters-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3120_CountTheNumberOfSpecialCharactersI_Approach1:
    def numberOfSpecialChars(self, word: str) -> int:
        s = set(word)
        return sum(c in s and c.upper() in s for c in string.ascii_lowercase)
