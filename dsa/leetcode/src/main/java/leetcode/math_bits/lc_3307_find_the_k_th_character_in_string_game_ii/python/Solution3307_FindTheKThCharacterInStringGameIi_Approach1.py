# Problem: Find the K-th Character in String Game II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3307_FindTheKThCharacterInStringGameIi_Approach1:
    def kthCharacter(self, k: int, operations: List[int]) -> str:
        ans = 0
        while k != 1:
            t = k.bit_length() - 1
            if (1 << t) == k:
                t -= 1
            k -= 1 << t
            if operations[t]:
                ans += 1
        return chr(ord("a") + (ans % 26))
