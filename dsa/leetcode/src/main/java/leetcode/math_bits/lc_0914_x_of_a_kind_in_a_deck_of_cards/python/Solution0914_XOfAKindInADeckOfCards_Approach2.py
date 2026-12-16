# Problem: X of a Kind in a Deck of Cards
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/x-of-a-kind-in-a-deck-of-cards/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0914_XOfAKindInADeckOfCards_Approach2(object):
    def hasGroupsSizeX(self, deck):
        from fractions import gcd
        vals = collections.Counter(deck).values()
        return reduce(gcd, vals) >= 2
