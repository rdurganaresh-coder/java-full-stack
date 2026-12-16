# Problem: Vowels Game in a String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/vowels-game-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3227_VowelsGameInAString_Approach1:
    def doesAliceWin(self, s: str) -> bool:
        return any(c in "aeiou" for c in s)
