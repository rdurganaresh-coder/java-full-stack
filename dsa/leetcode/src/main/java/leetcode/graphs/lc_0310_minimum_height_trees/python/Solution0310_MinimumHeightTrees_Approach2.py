# Problem: Minimum Height Trees
# Approach: ✅Detailed intuitive solution | Best Explanation | Dry Run | Hinglish solution | BFS | Topo Sort
# Source: https://leetcode.com/problems/minimum-height-trees/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict, deque
from typing import List

class Solution0310_MinimumHeightTrees_Approach2:
    def findMinHeightTrees(self, n: int, edges: List[List[int]]) -> List[int]:

        # Edge case: single node
        if n == 1:
            return [0]

        # Adjacency list
        adj = defaultdict(list)
        degree = [0] * n

        # Build graph
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)
            degree[u] += 1
            degree[v] += 1

        # Queue of leaf nodes
        q = deque()

        # Push initial leaf nodes
        for i in range(n):
            if degree[i] == 1:
                q.append(i)

        nodes = n

        # Trim leaves layer by layer
        while nodes > 2:
            size = len(q)
            nodes -= size

            for _ in range(size):
                curr = q.popleft()

                for nei in adj[curr]:
                    degree[nei] -= 1

                    # If it becomes a leaf
                    if degree[nei] == 1:
                        q.append(nei)

        # Remaining nodes are MHT roots
        return list(q)
