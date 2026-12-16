# Problem: Find the K-th Character in String Game II
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3307_FindTheKThCharacterInStringGameIi_Approach2:
    def kthCharacter(self, k: int, operations: List[int]) -> str:
        ans = 0
        k -= 1
        for i in range(k.bit_length() - 1, -1, -1):
            if (k >> i) & 1:
                ans += operations[i]
        return chr(ord("a") + (ans % 26))
