# Problem: Remove Letter To Equalize Frequency
# Approach: best solution using hashmap
# Source: https://leetcode.com/problems/remove-letter-to-equalize-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2423_RemoveLetterToEqualizeFrequency_Approach1:
    def equalFrequency(self, word: str) -> bool:
        d = {}
        for i in word:
            if i in d:
                d[i] += 1
            else:
                d[i] = 1
        for char in list(d.keys()):
            d[char] -= 1
            if d[char] == 0:
                del d[char]
            if len(set(d.values())) == 1:
                return True
            if char in d:
                d[char] += 1
            else:
                d[char] = 1
        return False
