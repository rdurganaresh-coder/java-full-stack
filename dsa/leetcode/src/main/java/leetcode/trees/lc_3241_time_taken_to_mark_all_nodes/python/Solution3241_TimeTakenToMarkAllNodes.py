# Problem: Time Taken to Mark All Nodes
# Approach: DP + Tree || 2 Times DFS || Java, Python, C++ || Farthest and Second Farthest || O(n)
# Source: https://leetcode.com/problems/time-taken-to-mark-all-nodes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3241_TimeTakenToMarkAllNodes:
    def __init__(self):
        # Adjacency list to store the tree structure
        self.adj = []
        # 2D list to store marking time for each node
        self.time = []
        # Variable to track whether the current node is odd
        self.is_odd = False

    def timeTaken(self, edges):
        n = len(edges) + 1  # Since there are (n-1) edges in a tree with n nodes
        self.adj = [[] for _ in range(n)]
        self.time = [[0, 0, -1] for _ in range(n)]  # Stores {max time, second max time, child contributing to max}

        # Build adjacency list from the given edges
        for edge in edges:
            self.adj[edge[0]].append(edge[1])
            self.adj[edge[1]].append(edge[0])

        # Step 1: Perform a bottom-up DFS to compute downward marking times
        self.compute_downward_marking_times(0, -1)

        # Step 2: Perform a top-down DFS to compute final marking times
        ans = [0] * n
        ans[0] = self.time[0][0]  # Root node marking time
        self.compute_final_marking_times(0, -1, ans)

        return ans

    def compute_downward_marking_times(self, node, parent):
        temp = [0, 0, -1]  # Initialize with default values

        for neighbor in self.adj[node]:
            if neighbor == parent:
                continue  # Skip parent node to prevent cycles

            new_path = self.compute_downward_marking_times(neighbor, node) + (1 if self.is_odd else 2)

            # Update the longest and second longest marking times for the node
            if temp[0] < new_path:
                temp[1] = temp[0]  # Update second max time
                temp[0] = new_path  # Update max time
                temp[2] = neighbor  # Store the child contributing to max time
            elif temp[1] < new_path:
                temp[1] = new_path  # Update second max time

        self.is_odd = node % 2 == 1  # Update odd/even status
        self.time[node] = temp
        return max(temp[0], temp[1])

    def compute_final_marking_times(self, node, parent, ans):
        for neighbor in self.adj[node]:
            if neighbor == parent:
                continue  # Skip parent node

            # Compute marking time considering parent contribution
            if self.time[node][2] == neighbor:
                new_path = self.time[node][1] + (2 if node % 2 == 0 else 1)
            else:
                new_path = self.time[node][0] + (2 if node % 2 == 0 else 1)

            ans[neighbor] = max(self.time[neighbor][0], new_path)

            # Update the longest and second longest marking times for the node
            if self.time[neighbor][0] < new_path:
                self.time[neighbor][1] = self.time[neighbor][0]  # Update second max time
                self.time[neighbor][0] = new_path  # Update max time
                self.time[neighbor][2] = node  # Store the child contributing to max time
            elif self.time[neighbor][1] < new_path:
                self.time[neighbor][1] = new_path  # Update second max time

            # Recursive call for the child node
            self.compute_final_marking_times(neighbor, node, ans)
