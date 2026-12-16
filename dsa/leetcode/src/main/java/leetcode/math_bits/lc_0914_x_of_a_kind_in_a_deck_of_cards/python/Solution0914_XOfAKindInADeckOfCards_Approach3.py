# Problem: X of a Kind in a Deck of Cards
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/x-of-a-kind-in-a-deck-of-cards/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0914_XOfAKindInADeckOfCards_Approach3:
    def hasGroupsSizeX(self, deck: list[int]) -> bool:
        from math import gcd
        from functools import reduce
        deckCnt = []
        for card in set(deck):
            deckCnt.append(deck.count(card))
        return reduce(gcd,deckCnt) > 1
