# Problem: Find Valid Pair of Adjacent Digits in String
# Approach: [Python3/C++/Java/Go] Counter - Simple Solution
# Source: https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2:
    def findValidPair(self, s: str) -> str:
        cnt = collections.Counter(s)
        for i, c in enumerate(s):
            if i == 0: continue
            if s[i] != s[i - 1] and cnt[s[i]] == int(s[i]) and cnt[s[i - 1]] == int(s[i - 1]):
                return s[i - 1: i + 1] 
        return ""
