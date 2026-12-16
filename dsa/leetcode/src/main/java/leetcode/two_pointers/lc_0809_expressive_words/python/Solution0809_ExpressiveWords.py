# Problem: Expressive Words
# Approach: ✅ Pythonic groupby + zip | O(n)
# Source: https://leetcode.com/problems/expressive-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0809_ExpressiveWords:
    def expressiveWords(self, s: str, words: list[str]) -> int:
        def groups(w):  # "heeello" -> ('h', 'e', 'l', 'o'), (1, 3, 2, 1)
            return zip(*((ch, len(list(gr))) for ch, gr in groupby(w)))

        chars, counts = groups(s)

        def stretchy(word: str) -> bool:
            wchars, wcounts = groups(word)
            return wchars == chars and all(c == w or c >= max(3, w) for c, w in zip(counts, wcounts))

        return sum(map(stretchy, words))
