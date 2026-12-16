# Problem: Minimum Amount of Damage Dealt to Bob
# Approach: [Java/C++/Python] Sorting nlog(n) Solution with Proof
# Source: https://leetcode.com/problems/minimum-amount-of-damage-dealt-to-bob/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3273_MinimumAmountOfDamageDealtToBob:
    def minDamage(self, power: int, damage: list[int], health: list[int]) -> int:
        n = len(damage)
        for i in range(n):
            health[i] = (health[i] + power - 1) // power
        indexes = sorted(
            range(n),
            key=cmp_to_key(lambda i, j: health[i] * damage[j] - health[j] * damage[i]),
        )
        res = 0
        curTime = 0
        for i in indexes:
            curTime += health[i]
            res += curTime * damage[i]
        return res
