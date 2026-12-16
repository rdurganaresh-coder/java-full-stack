# Problem: Find the K-th Character in String Game II
# Approach: O(n) Time, O(1) Space — No String Build! 🚀 || Python 100% beat
# Source: https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3307_FindTheKThCharacterInStringGameIi_Approach3:
    def kthCharacter(self, k: int, operations: List[int]) -> str:
        cnt = 0
        n = len(operations)
        length = pow(2, n-1)
        for i in range(n-1, -1, -1):
            if k > length:
                k -= length
                if operations[i] == 1:
                    cnt += 1
            length //= 2
        return chr(ord('a') + (cnt % 26))
