# Problem: Number of Strings That Appear as Substrings in Word
# Approach: Using npos, find, contains, indexOf | Beats 100%
# Source: https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach3:
    def numOfStrings(self, patterns: list[str], word: str) -> int:
        count = 0
        for s in patterns:
            if word.find(s) != -1: # return -1 when not found
                count += 1
        return count
