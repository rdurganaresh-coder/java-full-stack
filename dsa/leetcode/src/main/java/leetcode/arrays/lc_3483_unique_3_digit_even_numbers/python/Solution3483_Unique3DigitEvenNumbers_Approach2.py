# Problem: Unique 3-Digit Even Numbers
# Approach: ᯓ★ 100% Beats ⚡︎ O(1) Space • 2 Approach with Visuals ★ Less Theory • Pookie POTD! ✈︎
# Source: https://leetcode.com/problems/unique-3-digit-even-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3483_Unique3DigitEvenNumbers_Approach2:
    def totalNumbers(self, digits):
        n = len(digits)
        seen = set()

        for h in range(n):
            if digits[h] == 0:
                continue

            for t in range(n):
                if t == h:
                    continue

                for u in range(n):
                    if u == h or u == t:
                        continue

                    if digits[u] % 2 != 0:
                        continue

                    num = digits[h] * 100 + digits[t] * 10 + digits[u]
                    seen.add(num)

        return len(seen)
