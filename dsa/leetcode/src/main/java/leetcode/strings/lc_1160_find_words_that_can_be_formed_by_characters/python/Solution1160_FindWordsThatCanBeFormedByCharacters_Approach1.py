# Problem: Find Words That Can Be Formed by Characters
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1:
    def countCharacters(self, words: List[str], chars: str) -> int:
        counts = defaultdict(int)
        for c in chars:
            counts[c] += 1

        ans = 0
        for word in words:
            word_count = defaultdict(int)
            for c in word:
                word_count[c] += 1

            good = True
            for c, freq in word_count.items():
                if counts[c] < freq:
                    good = False
                    break

            if good:
                ans += len(word)

        return ans
