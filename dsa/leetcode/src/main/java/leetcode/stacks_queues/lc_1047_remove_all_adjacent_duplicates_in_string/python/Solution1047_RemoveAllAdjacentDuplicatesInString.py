# Problem: Remove All Adjacent Duplicates In String
# Approach: Remove Adjacent Duplicates in O(n) Time Using This One Stack Trick!
# Source: https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1047_RemoveAllAdjacentDuplicatesInString:
    def removeDuplicates(self, s: str) -> str:
        stack = []
        for char in s:
            if stack and stack[-1]==char:
                stack.pop()
            else:
                stack.append(char)
        return "".join(stack)
