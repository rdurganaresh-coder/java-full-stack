# Problem: Total Characters in String After Transformations I
# Approach: ✅ Five Simple Lines of Code
# Source: https://leetcode.com/problems/total-characters-in-string-after-transformations-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3335_TotalCharactersInStringAfterTransformationsI_Approach3:
    def lengthAfterTransformations(self, s: str, t: int) -> int:
        q = deque(itemgetter(*ascii_lowercase)(Counter(s)))
        for _ in range(t):
            q.appendleft(q.pop())
            q[1] += q[0]

        return sum(q)%(10**9+7)
