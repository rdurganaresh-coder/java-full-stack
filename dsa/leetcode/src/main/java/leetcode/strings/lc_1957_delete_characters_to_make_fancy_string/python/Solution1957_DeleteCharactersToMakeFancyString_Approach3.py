# Problem: Delete Characters to Make Fancy String
# Approach: 📉 Fancy String in O(N) Time — The Simplest Greedy Power Move
# Source: https://leetcode.com/problems/delete-characters-to-make-fancy-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1957_DeleteCharactersToMakeFancyString_Approach3:
    def makeFancyString(self, s: str) -> str:
        result = []
        for c in s:
            if len(result) >= 2 and result[-1] == c and result[-2] == c:
                continue
            result.append(c)
        return ''.join(result)
