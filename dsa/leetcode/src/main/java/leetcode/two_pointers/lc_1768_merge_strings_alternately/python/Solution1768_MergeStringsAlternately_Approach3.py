# Problem: Merge Strings Alternately
# Approach: 【Video】Simple Solution
# Source: https://leetcode.com/problems/merge-strings-alternately/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1768_MergeStringsAlternately_Approach3:
    def mergeAlternately(self, word1: str, word2: str) -> str:
        merged = []

        for a, b in zip(word1, word2):
            merged.append(a + b)

        merged.append(word1[len(word2):])
        merged.append(word2[len(word1):])

        return "".join(merged)
