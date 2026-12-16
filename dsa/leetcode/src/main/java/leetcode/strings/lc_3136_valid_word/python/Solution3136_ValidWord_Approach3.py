# Problem: Valid Word
# Approach: bitmask for vowel & bitset||beats 100%
# Source: https://leetcode.com/problems/valid-word/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3136_ValidWord_Approach3:
    def isValid(self, word: str) -> bool:
        n=len(word)
        if n<3: return False
        vowels=1|(1<<(ord('e')-97))|(1<<(ord('o')-97))|(1<<(ord('i')-97))|(1<<(ord('u')-97))
        v=0
        for c in word:
            if  not (c.isalpha() or c.isdigit()): return False
            if c.isalpha():
                i=ord(c)-97 if ord(c)>=97 else ord(c)-65
                v|=(1<<((vowels>>i)&1))
        return v==3
