# Problem: Find the Original Typed String I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-original-typed-string-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3330_FindTheOriginalTypedStringI_Approach1:
    def possibleStringCount(self, word: str) -> int:
        n, ans = len(word), 1
        for i in range(1, n):
            if word[i - 1] == word[i]:
                ans += 1
        return ans
