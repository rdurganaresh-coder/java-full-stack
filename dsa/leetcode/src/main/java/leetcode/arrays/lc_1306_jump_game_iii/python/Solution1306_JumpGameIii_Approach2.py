# Problem: Jump Game III
# Approach: BFS | video solution available
# Source: https://leetcode.com/problems/jump-game-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1306_JumpGameIii_Approach2:
    def canReach(self, arr: List[int], start: int) -> bool:
        n = len(arr)

        q = deque([start])
        vis = [False] * n

        vis[start] = True

        while q:

            i = q.popleft()

            if arr[i] == 0:
                return True

            forward = i + arr[i]
            backward = i - arr[i]

            if forward < n and not vis[forward]:
                vis[forward] = True
                q.append(forward)

            if backward >= 0 and not vis[backward]:
                vis[backward] = True
                q.append(backward)

        return False
