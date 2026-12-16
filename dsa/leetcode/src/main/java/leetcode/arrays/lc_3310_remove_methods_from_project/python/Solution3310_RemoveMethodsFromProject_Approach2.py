# Problem: Remove Methods From Project
# Approach: Breath First Search + Greedy | Simple Implementation
# Source: https://leetcode.com/problems/remove-methods-from-project/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3310_RemoveMethodsFromProject_Approach2:
    def remainingMethods(self, n: int, k: int, invocations: list[list[int]]) -> list[int]:
        edges = [[] for _ in range(n)]
        in_degree = [0] * n

        for u, v in invocations:
            edges[u].append(v)
            in_degree[v] += 1

        queue = collections.deque([k])
        sus = bytearray(n)
        sus[k] = 1

        while queue:
            u = queue.popleft()
            for v in edges[u]:
                in_degree[v] -= 1

                if sus[v] == 0:
                    queue.append(v)
                    sus[v] = 1

        can_remove_all = True
        for i in range(n):
            if sus[i] == 1 and in_degree[i] > 0:
                can_remove_all = False
                break

        if not can_remove_all:
            return list(range(n))

        return [i for i in range(n) if sus[i] == 0]
