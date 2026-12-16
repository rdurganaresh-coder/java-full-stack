# Problem: Check If Two String Arrays are Equivalent
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1662_CheckIfTwoStringArraysAreEquivalent_Approach1:
    def arrayStringsAreEqual(self, word1: List[str], word2: List[str]) -> bool:
        return ''.join(word1) == ''.join(word2)
