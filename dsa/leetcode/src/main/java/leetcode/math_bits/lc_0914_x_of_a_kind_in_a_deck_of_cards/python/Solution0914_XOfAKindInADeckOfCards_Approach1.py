# Problem: X of a Kind in a Deck of Cards
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/x-of-a-kind-in-a-deck-of-cards/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0914_XOfAKindInADeckOfCards_Approach1(object):
    def hasGroupsSizeX(self, deck):
        count = collections.Counter(deck)
        N = len(deck)
        for X in xrange(2, N+1):
            if N % X == 0:
                if all(v % X == 0 for v in count.values()):
                    return True
        return False
