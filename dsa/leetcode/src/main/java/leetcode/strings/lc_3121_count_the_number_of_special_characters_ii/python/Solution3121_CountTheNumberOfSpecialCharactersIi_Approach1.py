# Problem: Count the Number of Special Characters II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-the-number-of-special-characters-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3121_CountTheNumberOfSpecialCharactersIi_Approach1:
    def numberOfSpecialChars(self, word: str) -> int:
        last_low = [-1] * 26
        first_up = [-1] * 26
        for i, c in enumerate(word):
            if c.islower():
                last_low[ord(c) - ord('a')] = i
            else:
                idx = ord(c) - ord('A')
                if first_up[idx] == -1:
                    first_up[idx] = i
        ans = 0
        for i in range(26):
            if last_low[i] != -1 and first_up[i] != -1 and last_low[i] < first_up[i]:
                ans += 1
        return ans
