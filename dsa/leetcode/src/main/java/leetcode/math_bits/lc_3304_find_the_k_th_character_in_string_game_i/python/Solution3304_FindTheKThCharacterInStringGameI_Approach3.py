# Problem: Find the K-th Character in String Game I
# Approach: Python3 || 1 line, bit_count  || 99% / 97%
# Source: https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3304_FindTheKThCharacterInStringGameI_Approach3:
    def kthCharacter(self, k: int) -> str:

       return ascii_lowercase[(k-1).bit_count()]
