# Problem: Smallest Missing Genetic Value in Each Subtree
# Approach: Python (Simple DFS)
# Source: https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3:
    def smallestMissingValueSubtree(self, parents, nums):
        n, graph, node = len(parents), defaultdict(list), -1

        for i in range(n):
            if parents[i] != -1:
                graph[parents[i]].append(i)
            if nums[i] == 1:
                node = i

        def function(node):
            for neighbor in graph[node]:
                if neighbor not in visited:
                    visited.add(neighbor)
                    seen.add(nums[neighbor])
                    function(neighbor)

        missing, visited, seen, res = 1, set(), set(), [1]*n

        if node == -1:
            return res 

        while node != -1:
            visited.add(node)
            seen.add(nums[node])
            function(node)
            while missing in seen:
                missing += 1 
            res[node] = missing 
            node = parents[node]

        return res
