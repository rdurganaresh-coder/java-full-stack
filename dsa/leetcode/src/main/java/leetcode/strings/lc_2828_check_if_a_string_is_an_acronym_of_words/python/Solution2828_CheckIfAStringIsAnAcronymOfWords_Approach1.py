# Problem: Check if a String Is an Acronym of Words
# Approach: 🌟 Simplest Solution Python3 💯🔥
# Source: https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach1:
    def isAcronym(self, words: List[str], s: str) -> bool:
        if len(s) != len(words):
            return False
        for i in range(len(words)):
            if words[i][0] != s[i]:
                return False
        return True
