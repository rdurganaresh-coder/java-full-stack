# Problem: Short Encoding of Words
# Approach: [Python] Concise Brute Force & Trie Solutions with Explanation
# Source: https://leetcode.com/problems/short-encoding-of-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0820_ShortEncodingOfWords_Approach3:
    def minimumLengthEncoding(self, words: List[str]) -> int:
        words.sort(key=len, reverse=True)
        res = [suffix for suffix in words if not any(word.endswith(suffix) for word in res)]
        return sum(len(word) + 1 for word in res)  # append hash '#' symbol to each word that is not a suffix
