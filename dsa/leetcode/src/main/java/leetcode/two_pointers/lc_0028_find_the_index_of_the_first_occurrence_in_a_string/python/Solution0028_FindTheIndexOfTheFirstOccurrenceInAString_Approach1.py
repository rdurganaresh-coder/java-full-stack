# Problem: Find the Index of the First Occurrence in a String
# Approach: 【Video】Slicing approach
# Source: https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach1:
    def strStr(self, haystack: str, needle: str) -> int:

        if len(haystack) < len(needle):
            return -1

        for i in range(len(haystack)):
            if haystack[i:i+len(needle)] == needle:
                return i

        return -1
