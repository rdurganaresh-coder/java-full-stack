# Problem: Minimize the Total Price of the Trips
# Approach: Python | Parallel Trip Path Resolution via LCA Prefix Divergence & Reverse-BFS Tree DP
# Source: https://leetcode.com/problems/minimize-the-total-price-of-the-trips/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
from concurrent.futures import ThreadPoolExecutor
from typing import List, Dict, Tuple

class Solution2646_MinimizeTheTotalPriceOfTheTrips:
    def minimumTotalPrice(self, n: int, edges: List[List[int]], price: List[int], trips: List[List[int]]) -> int:
        # Build undirected adjacency list
        adj: Dict[int, List[int]] = {}
        for i in range(n):
            adj[i] = []
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        def find_root_path(target: int) -> List[int]:
            """Iterative BFS from root 0 returning the ordered node path [0, ..., target]."""
            if target == 0:
                return [0]

            parent: Dict[int, int] = {0: -1}
            queue = deque([0])

            while queue:
                curr = queue.popleft()
                if curr == target:
                    break
                for nxt in adj[curr]:
                    if nxt not in parent:
                        parent[nxt] = curr
                        queue.append(nxt)

            path: List[int] = []
            node = target
            while node != -1:
                path.append(node)
                node = parent[node]
            path.reverse()
            return path

        def resolve_trip_nodes(trip: List[int]) -> List[int]:
            """Combine root-to-u and root-to-v paths via LCA prefix divergence."""
            u, v = trip
            path_u = find_root_path(u)
            path_v = find_root_path(v)

            k = 0
            limit = min(len(path_u), len(path_v))
            while k < limit and path_u[k] == path_v[k]:
                k += 1

            # Ascend from u to LCA (exclusive), include LCA at index k - 1, then descend to v
            ascent = path_u[k:][::-1]
            lca_and_descent = path_v[k - 1 :]
            return ascent + lca_and_descent

        # Phase 1: Parallel trip path resolution over the read-only tree
        demand = [0] * n
        with ThreadPoolExecutor() as executor:
            for trip_nodes in executor.map(resolve_trip_nodes, trips):
                for node in trip_nodes:
                    demand[node] += 1

        # Phase 2: Iterative post-order Tree DP (House Robber on a tree)
        # Build parent pointers and BFS order rooted at 0 so we can process leaves upward
        tree_parent = [-1] * n
        bfs_order: List[int] = []
        queue = deque([0])
        visited = {0}

        while queue:
            curr = queue.popleft()
            bfs_order.append(curr)
            for nxt in adj[curr]:
                if nxt not in visited:
                    visited.add(nxt)
                    tree_parent[nxt] = curr
                    queue.append(nxt)

        # dp_full[u]: min subtree cost if node u pays full price
        # dp_half[u]: min subtree cost if node u pays half price
        dp_full = [price[i] * demand[i] for i in range(n)]
        dp_half = [(price[i] // 2) * demand[i] for i in range(n)]

        for u in reversed(bfs_order):
            p = tree_parent[u]
            if p != -1:
                # If parent p pays full price, child u can choose either full or half
                dp_full[p] += min(dp_full[u], dp_half[u])
                # If parent p pays half price, child u must pay full price
                dp_half[p] += dp_full[u]

        return min(dp_full[0], dp_half[0])
