# Problem: Vowels Game in a String
# Approach: Vowel bitmask 1-liner|0 beats 100%
# Source: https://leetcode.com/problems/vowels-game-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3227_VowelsGameInAString_Approach3:
    def doesAliceWin(self, s: str) -> bool:
        return any(((0x208222>>(ord(c)&31))&1) for c in s)
