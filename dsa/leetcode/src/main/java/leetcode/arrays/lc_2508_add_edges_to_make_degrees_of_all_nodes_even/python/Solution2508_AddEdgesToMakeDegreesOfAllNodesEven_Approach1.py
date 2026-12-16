# Problem: Add Edges to Make Degrees of All Nodes Even
# Approach: A Simple Python Solution to Build Graph Intuition
# Source: https://leetcode.com/problems/add-edges-to-make-degrees-of-all-nodes-even/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2508_AddEdgesToMakeDegreesOfAllNodesEven_Approach1:
    def isPossible(self, n: int, edges: List[List[int]]) -> bool:
        degree=[0]*(n+1)
        all_edges=defaultdict(set)
        for i in range(1,n+1):
            all_edges[i]
        for i in edges:
            degree[i[0]]+=1
            degree[i[1]]+=1
            all_edges[i[0]].add(i[1])
            all_edges[i[1]].add(i[0])
        odd=[]
        for i in range(len(degree)):
            if degree[i]%2==1:
                odd.append(i)
        if len(odd)==0:
            return True
        if len(odd)==2:
            if odd[0] not in all_edges[odd[1]]:
                return True
            for i in all_edges.keys():
                if odd[0] not in all_edges[i] and odd[1] not in all_edges[i]:
                    return True
            return False
        if len(odd)==4:
            if((odd[0] not in all_edges[odd[1]] and odd[2] not in all_edges[odd[3]]) or (odd[0] not in all_edges[odd[2]] and odd[1] not in all_edges[odd[3]]) or (odd[0] not in all_edges[odd[3]] and odd[2] not in all_edges[odd[1]])):
                return True
        return False
