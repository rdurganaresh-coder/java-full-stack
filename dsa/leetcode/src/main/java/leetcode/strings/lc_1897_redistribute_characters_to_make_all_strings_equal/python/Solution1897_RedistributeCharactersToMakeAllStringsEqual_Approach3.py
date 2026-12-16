# Problem: Redistribute Characters to Make All Strings Equal
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/redistribute-characters-to-make-all-strings-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3:
    def makeEqual(self, words: List[str]) -> bool:
        counts = [0] * 26
        for word in words:
            for c in word:
                counts[ord(c) - ord('a')] += 1

        n = len(words)
        for val in counts:
            if val % n != 0:
                return False

        return True
