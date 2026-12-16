# Problem: Shortest Distance to a Character
# Approach: BEATS 100% in O(n) Solution | Easy Logic
# Source: https://leetcode.com/problems/shortest-distance-to-a-character/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0821_ShortestDistanceToACharacter:
    def shortestToChar(self, s: str, c: str) -> List[int]:
        store = []
        count = 0
        res = []
        for i in range(len(s)):
            if s[i] == c:
                store.append(i)

        for i in range(len(s)):
            if s[i] == c:
                count += 1
                res.append(0)
            elif count == 0:
                res.append(abs(i - store[0]))
            elif count > 0 and count < len(store):
                if abs(i - store[count - 1]) < abs(i - store[count]):
                    res.append(abs(i - store[count - 1]))
                else:
                    res.append(abs(i - store[count]))
            elif count == len(store):
                res.append(abs(i - store[count - 1]))

        return res
