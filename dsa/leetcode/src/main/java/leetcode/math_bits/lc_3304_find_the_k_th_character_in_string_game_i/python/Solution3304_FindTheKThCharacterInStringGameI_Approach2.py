# Problem: Find the K-th Character in String Game I
# Approach: bit_ceil -> popcount 1-liner|C++ Py3 beats 100%
# Source: https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3304_FindTheKThCharacterInStringGameI_Approach2:
    def kthCharacter(self, k: int) -> str:
        return chr(97+(k-1).bit_count())
