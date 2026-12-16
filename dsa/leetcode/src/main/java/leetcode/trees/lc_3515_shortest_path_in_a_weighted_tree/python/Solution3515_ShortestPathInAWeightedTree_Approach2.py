# Problem: Shortest Path in a Weighted Tree
# Approach: FenTree + DFS - Deatailed Explanation - Python/Java/C++
# Source: https://leetcode.com/problems/shortest-path-in-a-weighted-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class FenTree:
    def __init__(self, n):
        self.n = n
        self.tree = [0 for _ in range(n + 1)]

    def update(self, i, d):
        while i <= self.n:
            self.tree[i] += d
            i += i & -i

    def query(self, i):
        s = 0
        while i:
            s += self.tree[i]
            i -= i & -i
        return s

    def range_update(self, l, r, d):
        self.update(l, d)
        self.update(r + 1, -d)

class Solution3515_ShortestPathInAWeightedTree_Approach2:
    def treeQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        adj = defaultdict(list)
        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))

        t_in = [0 for _ in range(n + 1)]
        t_out = [0 for _ in range(n +1)]
        dist = [0 for _ in range(n + 1)]
        timer = 1

        mp = {}

        def dfs(u, parent, d):
            nonlocal timer
            dist[u] = d
            t_in[u] = timer
            timer += 1
            for v, w in adj[u]:
                if v == parent:
                    continue
                mp[(u,v)] = w
                dfs(v, u, d + w)
            t_out[u] = timer - 1

        dfs(1, 0, 0)
        tree = FenTree(n)
        ans = []
        for q in queries:
            if q[0] == 1:
                _, u, v, new_w = q
                if t_in[u] < t_in[v]:
                    parent, child = u, v
                else:
                    parent, child = v, u
                old_w = mp[(parent, child)]
                d = new_w - old_w
                tree.range_update(t_in[child], t_out[child], d)
                mp[(parent, child)] = new_w
            elif q[0] == 2:
                _, x = q
                cur_dist = dist[x] + tree.query(t_in[x])
                ans.append(cur_dist)
            else:
                pass
        return ans
