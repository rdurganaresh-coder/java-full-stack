# Problem: Remove All Adjacent Duplicates in String II
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1209_RemoveAllAdjacentDuplicatesInStringIi:
    def removeDuplicates(self, s: str, k: int) -> str:
        stack = []  # [char, count]

        for c in s:
            if stack and stack[-1][0] == c:
                stack[-1][1] += 1
            else:
                stack.append([c, 1])

            if stack[-1][1] == k:
                stack.pop()

        res = ""
        for char, count in stack:
            res += char * count

        return res
