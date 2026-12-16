# Problem: Check if a String Is an Acronym of Words
# Approach: Python code | Beats 100% | Simple approach
# Source: https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2828_CheckIfAStringIsAnAcronymOfWords_Approach2:
    def isAcronym(self, words: List[str], s: str) -> bool:
        s1 = ""
        for word in words:
            s1 += word[0]
        return True if s1 == s else False
