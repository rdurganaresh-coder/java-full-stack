# Problem: Check if Word Can Be Placed In Crossword
# Approach: Python 3   ||   7 lines, with a brief explanation   ||   T/S: 89%  / 21%
# Source: https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2018_CheckIfWordCanBePlacedInCrossword_Approach1:
    def placeWordInCrossword(self, board: List[List[str]], word: str) -> bool:

        n, words = len(word), [word,word[::-1]]

        for brd  in (board, zip(*board)):

            brd = chain(*[''.join(row).split('#') for row in brd])

            for s, w in product(brd,words):
                if len(s) == n and all(s[i] in [' ', w[i]] for i in range(n)):
                    return True

        return  False
