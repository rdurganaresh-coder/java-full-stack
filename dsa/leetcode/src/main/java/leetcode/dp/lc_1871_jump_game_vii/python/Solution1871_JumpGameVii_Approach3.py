# Problem: Jump Game VII
# Approach: The Simplest Accepted BFS Solution You’ll Find | C++ Java Python | O(n) Explained
# Source: https://leetcode.com/problems/jump-game-vii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution1871_JumpGameVii_Approach3:
    def canReach(self, s: str, minJump: int, maxJump: int) -> bool:

        n = len(s)

        q = deque([0])

        further = 0

        while q:

            idx = q.popleft()

            if idx == n - 1:
                return True

            l = max(further + 1, idx + minJump)
            r = min(idx + maxJump, n - 1)

            for k in range(l, r + 1):

                if s[k] == '0':
                    q.append(k)

            further = max(further, r)

        return False
