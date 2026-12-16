# Problem: Find Words That Can Be Formed by Characters
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1160_FindWordsThatCanBeFormedByCharacters_Approach2:
    def countCharacters(self, words: List[str], chars: str) -> int:
        counts = [0] * 26
        for c in chars:
            counts[ord(c) - ord("a")] += 1

        ans = 0
        for word in words:
            word_count = [0] * 26
            for c in word:
                word_count[ord(c) - ord("a")] += 1

            good = True
            for i in range(26):
                if counts[i] < word_count[i]:
                    good = False
                    break

            if good:
                ans += len(word)

        return ans
