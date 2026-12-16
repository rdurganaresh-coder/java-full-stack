# Problem: Find Words That Can Be Formed by Characters
# Approach: 【Video】Give me 5 minutes - How we think about a solution
# Source: https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1160_FindWordsThatCanBeFormedByCharacters_Approach3:
    def countCharacters(self, words: List[str], chars: str) -> int:
        ch = {}

        for c in chars:
            ch[c] = 1 + ch.get(c, 0)

        res = 0
        for word in words:
            copy = ch.copy()

            for c in word:
                if c in copy and copy[c] != 0:
                    copy[c] -= 1
                else:
                    res -= len(word)                    
                    break

            res += len(word)

        return res
