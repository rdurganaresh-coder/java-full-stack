# Problem: Number of Restricted Paths From First to Last Node
# Approach: Python | C++ DIjkstra + TopologicaSorting + DP
# Source: https://leetcode.com/problems/number-of-restricted-paths-from-first-to-last-node/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2:
    def dijkstra(self, source: int, edges: list[list[int]], costs: list[int]) -> None:
        adj_list: dict[int, list[tuple[int, int]]] = defaultdict(list)
        for u, v, c in edges:
            adj_list[u].append((v, c))
            adj_list[v].append((u, c))
        min_heap: list[tuple[int, int]] = [(0, source)]
        while min_heap:
            cost, vertex = heapq.heappop(min_heap)
            for neighbor, price in adj_list[vertex]:
                next_cost: int = cost + price
                if next_cost >= costs[neighbor]: continue
                costs[neighbor] = next_cost
                heapq.heappush(min_heap, (next_cost, neighbor))

    def countRestrictedPaths(self, n: int, edges: List[List[int]]) -> int:
        costs: list[int] = [float('inf')] * (n + 1)
        costs[n] = 0
        self.dijkstra(n, edges, costs)
        in_degree: list[int] = [0] * (n + 1)
        adj_list: dict[int, list[int]] = defaultdict(list)
        for u, v, c in edges:
            if costs[u] > costs[v]:
                in_degree[v] += 1
                adj_list[u].append(v)
            elif costs[v] > costs[u]:
                in_degree[u] += 1
                adj_list[v].append(u)
        nodes: list[int] = deque()
        for vertex in range(1, n + 1):
            if in_degree[vertex]: continue
            nodes.append(vertex)
        topological_order: list[int] = []
        while nodes:
            node: int = nodes.popleft()
            topological_order.append(node)
            for neighbor in adj_list[node]:
                in_degree[neighbor] -= 1
                if not in_degree[neighbor]: nodes.append(neighbor)
        dp: list[int] = [0] * (n + 1)
        dp[1] = 1
        mod: int = 10**9 + 7
        for vertex in topological_order:
            for neighbor in adj_list[vertex]:
                dp[neighbor] = (dp[neighbor] + dp[vertex]) % mod
        return dp[n]
