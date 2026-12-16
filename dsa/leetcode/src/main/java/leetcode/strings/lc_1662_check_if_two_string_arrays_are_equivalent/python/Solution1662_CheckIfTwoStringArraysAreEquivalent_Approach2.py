# Problem: Check If Two String Arrays are Equivalent
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach2:
    def arrayStringsAreEqual(self, word1: List[str], word2: List[str]) -> bool:
        list1 = []
        list2 = []
        for s in word1:
            for c in s:
                list1.append(c)
        for s in word2:
            for c in s:
                list2.append(c)
        if len(list1) != len(list2):
            return False
        for i in range(len(list1)):
            if list1[i] != list2[i]:
                return False
        return True
