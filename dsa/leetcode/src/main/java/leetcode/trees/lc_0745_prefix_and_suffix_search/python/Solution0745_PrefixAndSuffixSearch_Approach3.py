# Problem: Prefix and Suffix Search
# Approach: Single hashmap | simple approach | beats 92% | python |  15 lines code
# Source: https://leetcode.com/problems/prefix-and-suffix-search/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class WordFilter:
    def __init__(self, words: List[str]):
        self.map = {}

        for widx, w in enumerate(words):

            for i in range( len(w) ):
                prefix = w[:i+1]

                for j in range( len(w) ):
                    suffix = w[j:]

                    # for all possible prefix suffix queries that might route
                    # to current word. We set it in dictionary overriding previously
                    # inserted values to get the maximum index
                    key = prefix + '|' + suffix
                    self.map[key] = widx

    def f(self, pref: str, suff: str) -> int:
        key = pref + '|' + suff
        return self.map.get(key, -1)
