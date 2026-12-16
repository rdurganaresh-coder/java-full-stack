# Problem: Count Substrings Starting and Ending with Given Character
# Approach: A quick Mathematical Approach || 0ms!!
# Source: https://leetcode.com/problems/count-substrings-starting-and-ending-with-given-character/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3084_CountSubstringsStartingAndEndingWithGivenCharacter:
    def countSubstrings(self, s: str, c: str) -> int:
        n = 0
        for i in s:
            if i == c:
                n += 1
        return n + (n - 1) * n // 2
