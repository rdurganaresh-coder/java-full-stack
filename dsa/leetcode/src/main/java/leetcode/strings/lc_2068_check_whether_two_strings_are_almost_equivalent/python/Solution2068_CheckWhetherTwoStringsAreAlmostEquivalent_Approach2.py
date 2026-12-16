# Problem: Check Whether Two Strings are Almost Equivalent
# Approach: 🚀Two Pass HashMap Comparison | Easy | Beginner Guide🔥
# Source: https://leetcode.com/problems/check-whether-two-strings-are-almost-equivalent/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2068_CheckWhetherTwoStringsAreAlmostEquivalent_Approach2:
    def checkAlmostEquivalent(self, word1: str, word2: str) -> bool:
        hashmap1 = {}
        hashmap2 = {}
        for i in word1: 
            if i in hashmap1:
                hashmap1[i] += 1
            else:
                hashmap1[i] = 1
        for i in word2:
            if i in hashmap2:
                hashmap2[i] += 1
            else:
                hashmap2[i] = 1
        for key,val in hashmap1.items():
            if key not in hashmap2 and val > 3: 
                return False
            elif key in hashmap2:
                if abs(val - hashmap2[key]) > 3:
                    return False
        for key,val in hashmap2.items():
            if key not in hashmap1 and val > 3:
                return False
            elif key in hashmap1:
                if abs(val - hashmap1[key]) > 3:
                    return False
        return True
