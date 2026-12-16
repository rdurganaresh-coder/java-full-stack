# Problem: Short Encoding of Words
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/short-encoding-of-words/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0820_ShortEncodingOfWords_Approach1(object):
    def minimumLengthEncoding(self, words):
        good = set(words)
        for word in words:
            for k in range(1, len(word)):
                good.discard(word[k:])

        return sum(len(word) + 1 for word in good)
