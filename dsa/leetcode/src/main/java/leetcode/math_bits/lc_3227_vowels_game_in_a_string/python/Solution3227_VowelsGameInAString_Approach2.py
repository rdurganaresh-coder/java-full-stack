# Problem: Vowels Game in a String
# Approach: Overthinking Not Required: Just Find a Vowel! 😉
# Source: https://leetcode.com/problems/vowels-game-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3227_VowelsGameInAString_Approach2:
    def doesAliceWin(self, s: str) -> bool:
        for c in s:
            if c in "aeiou":
                return True
        return False
