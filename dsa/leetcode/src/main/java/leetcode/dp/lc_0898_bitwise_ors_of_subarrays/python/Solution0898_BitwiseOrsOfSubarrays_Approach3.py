# Problem: Bitwise ORs of Subarrays
# Approach: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
# Source: https://leetcode.com/problems/bitwise-ors-of-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0898_BitwiseOrsOfSubarrays_Approach3:
    def subarrayBitwiseORs(self, arr):
        res = set()
        cur = set()

        for num in arr:
            next_set = {num}
            for x in cur:
                next_set.add(x | num)
            cur = next_set
            res.update(cur)

        return len(res)
