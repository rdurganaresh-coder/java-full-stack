# Problem: Counting Words With a Given Prefix
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/counting-words-with-a-given-prefix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2185_CountingWordsWithAGivenPrefix_Approach2:
    def prefixCount(self, words: List[str], pref: str) -> int:
        return sum(word.startswith(pref) for word in words)
