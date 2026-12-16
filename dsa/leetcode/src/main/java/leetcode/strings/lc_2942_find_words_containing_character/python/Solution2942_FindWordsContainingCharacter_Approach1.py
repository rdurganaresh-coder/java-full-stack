# Problem: Find Words Containing Character
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-words-containing-character/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2942_FindWordsContainingCharacter_Approach1:
    def findWordsContaining(self, words: List[str], x: str) -> List[int]:
        res = []
        n = len(words)
        for i in range(n):
            if x in words[i]:
                res.append(i)
        return res
