# Problem: Longest Word in Dictionary
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/longest-word-in-dictionary/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0720_LongestWordInDictionary_Approach1(object):
    def longestWord(self, words):
        wordset = set(words)
        words.sort(key = lambda c: (-len(c), c))
        for word in words:
            if all(word[:k] in wordset for k in xrange(1, len(word))):
                return word

        return ""
