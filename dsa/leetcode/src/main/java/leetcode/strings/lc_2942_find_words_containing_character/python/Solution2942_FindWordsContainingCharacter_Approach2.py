# Problem: Find Words Containing Character
# Approach: Easy string ->1-liner|C C++ Py3 beats 100%
# Source: https://leetcode.com/problems/find-words-containing-character/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2942_FindWordsContainingCharacter_Approach2:
    def findWordsContaining(self, words: List[str], x: str) -> List[int]:
        return [i for i, w in enumerate(words) if w.find(x)!=-1]
