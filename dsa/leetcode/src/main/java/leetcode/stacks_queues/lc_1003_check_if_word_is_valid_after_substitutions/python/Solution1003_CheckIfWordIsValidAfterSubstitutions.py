# Problem: Check If Word Is Valid After Substitutions
# Approach: python3
# Source: https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1003_CheckIfWordIsValidAfterSubstitutions:
    def isValid(self, s: str) -> bool:
        if s == "abc" :
            return True
        if s[0] != "a" or s[-1] != "c" :
            return False
        l = list(s)
        for j in range(len(l)) :
            for i in range(0,len(l)-2) :
                if l == ["a","b","c"] :
                    return True
                if i + 2 <= len(l) - 1 :
                    if l[i] + l[i+1] + l[i+2] == "abc" :
                        for x in range(3) :
                            l.pop(i)
        if len(l) == 0 :
            return True
        return False
