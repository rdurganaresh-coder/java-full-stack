# Problem: Find the Original Typed String I
# Approach: counting principle --- add vs subtract||C++100% Py3 1-liner
# Source: https://leetcode.com/problems/find-the-original-typed-string-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3330_FindTheOriginalTypedStringI_Approach3:
    def possibleStringCount(self, word: str) -> int:
        return len(word)-sum(word[i]!=word[i-1] for i in range(1, len(word)))
