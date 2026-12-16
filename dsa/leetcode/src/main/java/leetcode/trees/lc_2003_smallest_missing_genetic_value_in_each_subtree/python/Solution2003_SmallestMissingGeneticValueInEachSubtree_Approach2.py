# Problem: Smallest Missing Genetic Value in Each Subtree
# Approach: O(N) DFS
# Source: https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2:
    def smallestMissingValueSubtree(self, parents: list[int], nums: list[int]) -> list[int]:

        l = len(nums)
        graph = defaultdict(list)

        for child, parent in enumerate(parents):
            if parent == -1:
                continue
            graph[parent].append(child)

        ans = [1] * l

        queue = deque()
        node = -1

        for i, num in enumerate(nums):
            if num == 1:
                node = i
                break

        if node == -1:
            return ans

        while node != -1:
            queue.append(node)

            node = parents[node]

        visitedNode = set()
        visitedValue = set()

        def dfs(node):
            visitedValue.add(nums[node])

            for child in graph[node]:
                if child in visitedNode:
                    continue

                visitedNode.add(child)   
                dfs(child)

        mini = 1

        while len(queue):
            node = queue.popleft()

            dfs(node)

            while mini in visitedValue:
                mini += 1

            ans[node] = mini

        return ans
