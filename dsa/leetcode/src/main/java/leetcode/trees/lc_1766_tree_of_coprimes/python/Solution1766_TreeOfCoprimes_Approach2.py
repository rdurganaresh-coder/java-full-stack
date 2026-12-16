# Problem: Tree of Coprimes
# Approach: Python (Simple DFS)
# Source: https://leetcode.com/problems/tree-of-coprimes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1766_TreeOfCoprimes_Approach2:
    def getCoprimes(self, nums, edges):
        n = len(nums)

        graph, parent = defaultdict(list), defaultdict(int)

        for u,v in edges:
            graph[u].append(v)
            graph[v].append(u)


        parent[0] = -1 

        def function(node,par):
            for neighbor in graph[node]:
                if neighbor != par:
                    parent[neighbor] = node 
                    function(neighbor,node)

        function(0,-1)


        dict1 = {}

        def kunction(node,node_value):
            if node == -1:
                return -1 

            if (node,node_value) in dict1:
                return dict1[(node,node_value)]

            p = parent[node]

            if math.gcd(nums[p],node_value) == 1:
                return p 

            dict1[(node,node_value)] = kunction(p,node_value)

            return dict1[(node,node_value)]

        return [kunction(i,nums[i]) for i in range(n)]
