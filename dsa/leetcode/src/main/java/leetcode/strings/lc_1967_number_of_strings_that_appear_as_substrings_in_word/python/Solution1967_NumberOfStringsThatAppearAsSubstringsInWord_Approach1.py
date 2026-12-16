# Problem: Number of Strings That Appear as Substrings in Word
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1:
    def numOfStrings(self, patterns: List[str], word: str) -> int:
        def check(pattern: str, word: str) -> bool:
            m = len(pattern)
            n = len(word)
            for i in range(n - m + 1):
                flag = True
                for j in range(m):
                    if word[i + j] != pattern[j]:
                        flag = False
                        break
                if flag:
                    return True
            return False

        res = 0
        for pattern in patterns:
            res += check(pattern, word)
        return res
