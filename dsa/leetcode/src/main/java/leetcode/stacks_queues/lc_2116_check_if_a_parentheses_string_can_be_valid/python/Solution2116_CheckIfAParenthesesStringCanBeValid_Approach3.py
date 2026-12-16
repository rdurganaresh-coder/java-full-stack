# Problem: Check if a Parentheses String Can Be Valid
# Approach: ✅🔥Simple Balance -> 2 Methods Detailed Solution 
# Source: https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3:
    def canBeValid(self, s: str, locked: str) -> bool:
        stringLength = len(s)

        if stringLength % 2 == 1:
            return False

        openIndices = []
        unlockedIndices = []

        for i in range(stringLength):
            if locked[i] == '0':
                unlockedIndices.append(i)
            elif s[i] == '(':
                openIndices.append(i)
            elif s[i] == ')':
                if openIndices:
                    openIndices.pop()
                elif unlockedIndices:
                    unlockedIndices.pop()
                else:
                    return False

        while openIndices and unlockedIndices and openIndices[-1] < unlockedIndices[-1]:
            openIndices.pop()
            unlockedIndices.pop()

        if not openIndices and unlockedIndices:
            return len(unlockedIndices) % 2 == 0

        return not openIndices
