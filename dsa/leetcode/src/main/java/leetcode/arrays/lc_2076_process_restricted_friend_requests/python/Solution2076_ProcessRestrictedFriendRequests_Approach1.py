# Problem: Process Restricted Friend Requests
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/process-restricted-friend-requests/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Union-find template
class UnionFind:
    def __init__(self, n: int):
        self.parent = list(range(n))
        self.size = [1] * n
        self.n = n
        # Current number of connected components
        self.setCount = n

    def findset(self, x: int) -> int:
        if self.parent[x] == x:
            return x
        self.parent[x] = self.findset(self.parent[x])
        return self.parent[x]

    def unite(self, x: int, y: int) -> bool:
        x, y = self.findset(x), self.findset(y)
        if x == y:
            return False
        if self.size[x] < self.size[y]:
            x, y = y, x
        self.parent[y] = x
        self.size[x] += self.size[y]
        self.setCount -= 1
        return True

    def connected(self, x: int, y: int) -> bool:
        x, y = self.findset(x), self.findset(y)
        return x == y


class Solution2076_ProcessRestrictedFriendRequests_Approach1:
    def friendRequests(
        self, n: int, restrictions: List[List[int]], requests: List[List[int]]
    ) -> List[bool]:
        uf = UnionFind(n)
        ans = list()

        for req in requests:
            x, y = uf.findset(req[0]), uf.findset(req[1])
            if x != y:
                check = True
                for res in restrictions:
                    u, v = uf.findset(res[0]), uf.findset(res[1])
                    if (x == u and y == v) or (x == v and y == u):
                        check = False
                        break
                if check:
                    ans.append(True)
                    uf.unite(x, y)
                else:
                    ans.append(False)
            else:
                ans.append(True)

        return ans
