# Problem: Build a Matrix With Conditions
# Approach: Graph solution and runtime beats 97.22% [EXPLAINED]
# Source: https://leetcode.com/problems/build-a-matrix-with-conditions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2392_BuildAMatrixWithConditions_Approach3:
    def buildMatrix(self, k: int, rowConditions: list[list[int]], colConditions: list[list[int]]) -> list[list[int]]:

        # Helper function to perform topological sorting using Kahn's algorithm
        def topological_sort(conditions, k):
            graph = defaultdict(list)
            in_degree = [0] * (k + 1)

            # Build graph and in-degree array
            for u, v in conditions:
                graph[u].append(v)
                in_degree[v] += 1

            # Queue for nodes with in-degree of 0
            queue = deque([i for i in range(1, k + 1) if in_degree[i] == 0])
            order = []

            while queue:
                node = queue.popleft()
                order.append(node)
                for neighbor in graph[node]:
                    in_degree[neighbor] -= 1
                    if in_degree[neighbor] == 0:
                        queue.append(neighbor)

            # If the order does not contain all elements, a cycle exists
            return order if len(order) == k else []

        # Get the topological order for row and column conditions
        row_order = topological_sort(rowConditions, k)
        col_order = topological_sort(colConditions, k)

        # If no valid order exists, return an empty matrix
        if not row_order or not col_order:
            return []

        # Create an empty k x k matrix
        matrix = [[0] * k for _ in range(k)]

        # Map each number to its row and column position
        row_pos = {num: idx for idx, num in enumerate(row_order)}
        col_pos = {num: idx for idx, num in enumerate(col_order)}

        # Fill the matrix
        for num in range(1, k + 1):
            matrix[row_pos[num]][col_pos[num]] = num

        return matrix
