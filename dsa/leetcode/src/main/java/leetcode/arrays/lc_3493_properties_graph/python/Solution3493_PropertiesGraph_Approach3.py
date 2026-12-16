# Problem: Properties Graph
# Approach: Easy & Detailed Explanation✅ | DSU | Union - Find | C++ | Java | Python | Js 
# Source: https://leetcode.com/problems/properties-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict

class Solution3493_PropertiesGraph_Approach3:
    def __init__(self):
        self.parent = {}  # Dictionary for parent references in union-find
        self.rank = {}  # Dictionary for rank of sets

    def find(self, i):
        """Find the root of node i with path compression."""
        if self.parent[i] != i:
            self.parent[i] = self.find(self.parent[i])  # Path compression
        return self.parent[i]

    def unite(self, i, k):
        """Union by rank of two sets."""
        a = self.find(i)
        b = self.find(k)

        if a != b:  # Merge only if they are in different sets
            if self.rank[a] > self.rank[b]:
                self.parent[b] = a
            elif self.rank[a] < self.rank[b]:
                self.parent[a] = b
            else:
                self.parent[b] = a
                self.rank[a] += 1

    def numberOfComponents(self, p, k):
        n = len(p)  # Number of nodes

        # Initialize union-find structure
        for i in range(n):
            self.parent[i] = i
            self.rank[i] = 0

        # Create a dictionary to store element occurrences per node
        mp = [defaultdict(int) for _ in range(n)]
        for i in range(n):
            for num in p[i]:
                mp[i][num] += 1

        # Compare each pair of nodes to check common elements
        for i in range(n):
            for j in range(i + 1, n):
                cmn = sum(1 for num in mp[i] if num in mp[j])

                # If the count of common elements is >= k, merge the sets
                if cmn >= k:
                    self.unite(i, j)

        # Count the number of unique connected components
        return len(set(self.find(i) for i in range(n)))
