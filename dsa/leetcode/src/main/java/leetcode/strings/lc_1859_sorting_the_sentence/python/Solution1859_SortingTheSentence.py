# Problem: Sorting the Sentence
# Approach: Python3 || no sort   || T/S: 94% / 93%
# Source: https://leetcode.com/problems/sorting-the-sentence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1859_SortingTheSentence:
    def sortSentence(self, s: str) -> str:

        words = [''] * 9
        sParsed = s.split()                 # <-- 1)

        for word in sParsed:                # <-- 2)
            j = ord(word[-1]) - 49
            words[j] = word[:-1]

        return " ".join(words).rstrip()     # <-- 3)
