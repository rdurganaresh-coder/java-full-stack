# Problem: Remove Letter To Equalize Frequency
# Approach: 🌟 Simplest Solution Python3 💯🔥
# Source: https://leetcode.com/problems/remove-letter-to-equalize-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2423_RemoveLetterToEqualizeFrequency_Approach2:
    def equalFrequency(self, word: str) -> bool:
        c = Counter(word)
        freq = [v for v in c.values()]
        for i in range(len(freq)):
            freq[i] -= 1
            if len(set(freq)) == 1:
                return True
            if freq[i] == 0:
                if len(set(freq)) == 2:
                    return True
            freq[i] += 1
        return False
